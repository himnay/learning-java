package com.org.java.concurrent;

import org.junit.jupiter.api.Test;

import java.util.concurrent.*;
import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.*;

class SemaphoreTest {

    private static final int NUM_INCREMENTS = 10_000;

    @Test
    void semaphore1_guaranteesExclusiveAccess() {
        Semaphore semaphore = new Semaphore(1);
        int[] count = {0}; // a plain int: only the semaphore protects count++
        ExecutorService executor = Executors.newFixedThreadPool(2);

        IntStream.range(0, NUM_INCREMENTS).forEach(i ->
                executor.submit(() -> {
                    semaphore.acquireUninterruptibly();
                    try { count[0]++; } finally { semaphore.release(); }
                }));

        ConcurrentUtils.stop(executor);
        assertEquals(NUM_INCREMENTS, count[0]);
    }

    @Test
    void semaphore5_letsFiveThreadsInAndKeepsTheSixthOut() throws Exception {
        Semaphore semaphore = new Semaphore(5);
        CountDownLatch fiveInside = new CountDownLatch(5);
        CountDownLatch leave = new CountDownLatch(1);
        ExecutorService executor = Executors.newFixedThreadPool(5);

        IntStream.range(0, 5).forEach(i ->
                executor.submit(() -> {
                    semaphore.acquire();
                    try {
                        fiveInside.countDown();
                        return leave.await(5, TimeUnit.SECONDS); // stay inside until the sixth has tried
                    } finally {
                        semaphore.release();
                    }
                }));

        assertTrue(fiveInside.await(5, TimeUnit.SECONDS)); // all five hold a permit at the same time
        assertFalse(semaphore.tryAcquire());               // no permit left for a sixth
        leave.countDown();
        assertTrue(semaphore.tryAcquire(5, TimeUnit.SECONDS)); // one is free as soon as a thread leaves
        ConcurrentUtils.stop(executor);
    }

    @Test
    void acquire_release_basicBehavior() throws InterruptedException {
        Semaphore sem = new Semaphore(2);
        sem.acquire();
        sem.acquire();
        assertEquals(0, sem.availablePermits());
        sem.release();
        assertEquals(1, sem.availablePermits());
    }
}
