package com.org.java24;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Before Java 24 a virtual thread that blocked inside synchronized kept ("pinned") its carrier thread.
 * With as many blocked threads as carriers, no other virtual thread could run. JEP 491 removed that.
 */
@DisplayName("Virtual threads and synchronized without pinning (Java 24)")
class SynchronizedVirtualThreadsTest {

    @Test
    @DisplayName("Far more virtual threads than carriers can block inside synchronized at once")
    void blockingInsideSynchronizedFreesTheCarrier() throws InterruptedException {
        // By default there is one carrier per processor
        int count = Runtime.getRuntime().availableProcessors() * 4;
        CountDownLatch allInside = new CountDownLatch(count);
        CountDownLatch release = new CountDownLatch(1);
        List<Thread> threads = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            Object ownLock = new Object(); // no contention: this is only about blocking while holding a monitor
            threads.add(Thread.startVirtualThread(() -> {
                synchronized (ownLock) {
                    allInside.countDown();
                    try {
                        release.await();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
            }));
        }

        // With pinning the first threads would hold every carrier and the rest would never start
        assertTrue(allInside.await(10, TimeUnit.SECONDS));
        release.countDown();
        for (Thread t : threads) t.join();
    }

    @Test
    @DisplayName("synchronized still gives mutual exclusion between virtual threads")
    void synchronizedStillExcludes() throws InterruptedException {
        Object lock = new Object();
        int[] count = {0};
        List<Thread> threads = new ArrayList<>();
        for (int i = 0; i < 1_000; i++) {
            threads.add(Thread.startVirtualThread(() -> {
                synchronized (lock) {
                    count[0]++;
                }
            }));
        }
        for (Thread t : threads) t.join();
        assertEquals(1_000, count[0]);
    }
}
