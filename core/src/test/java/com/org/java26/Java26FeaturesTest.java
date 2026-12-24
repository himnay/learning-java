package com.org.java26;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.net.http.HttpClient;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;

/**
 * APIs added in Java 26. LazyConstant and List.ofLazy are preview APIs, in Java 27 too, so they need
 * --enable-preview. The others are final.
 */
@DisplayName("Java 26 Features")
class Java26FeaturesTest {

    // ---------------------------------------------------------------------------
    // Lazy constants (preview): computed on first use, at most once, then never changed.
    // They replace hand-written lazy initialisation with double-checked locking.
    // ---------------------------------------------------------------------------

    @Test
    @DisplayName("LazyConstant (preview) runs its function on the first get() and only then")
    void lazyConstantIsComputedOnce() {
        AtomicInteger calls = new AtomicInteger();
        LazyConstant<String> config = LazyConstant.of(() -> "loaded " + calls.incrementAndGet());

        assertEquals(0, calls.get()); // creating it computes nothing
        assertEquals("loaded 1", config.get());
        assertEquals("loaded 1", config.get());
        assertEquals(1, calls.get());
    }

    @Test
    @DisplayName("LazyConstant (preview) computes once even when many threads ask at the same time")
    void lazyConstantIsThreadSafe() throws InterruptedException {
        AtomicInteger calls = new AtomicInteger();
        LazyConstant<Integer> constant = LazyConstant.of(calls::incrementAndGet);

        List<Thread> threads = java.util.stream.IntStream.range(0, 100)
                .mapToObj(_ -> Thread.startVirtualThread(constant::get))
                .toList();
        for (Thread t : threads) t.join();

        assertEquals(1, calls.get());
    }

    @Test
    @DisplayName("List.ofLazy (preview) computes each element when it is first read")
    void lazyListComputesPerElement() {
        AtomicInteger calls = new AtomicInteger();
        List<Integer> squares = List.ofLazy(10, i -> {
            calls.incrementAndGet();
            return i * i;
        });

        assertEquals(10, squares.size());
        assertEquals(49, squares.get(7));
        assertEquals(1, calls.get()); // only element 7 was computed
    }

    // ---------------------------------------------------------------------------
    // Small final API additions
    // ---------------------------------------------------------------------------

    @Test
    @DisplayName("UUID.ofEpochMillis creates a version 7 UUID that starts with the timestamp")
    void uuidVersion7() {
        long timestamp = 1_700_000_000_000L;
        UUID id = UUID.ofEpochMillis(timestamp);
        assertEquals(7, id.version());
        assertEquals(timestamp, id.getMostSignificantBits() >>> 16); // the first 48 bits

        // so ids sort by creation time, which keeps database index inserts at the end
        UUID later = UUID.ofEpochMillis(timestamp + 1);
        assertTrue(id.toString().compareTo(later.toString()) < 0);
    }

    @Test
    @DisplayName("Comparator.max and min pick one of two values")
    void comparatorMaxAndMin() {
        Comparator<String> byLength = Comparator.comparingInt(String::length);
        assertEquals("three", byLength.max("one", "three"));
        assertEquals("one", byLength.min("one", "three"));
        assertEquals("one", byLength.max("one", "two")); // equal: the first argument wins
    }

    @Test
    @DisplayName("HttpClient can speak HTTP/3, but only when asked to")
    void http3IsOptIn() {
        try (HttpClient byDefault = HttpClient.newHttpClient();
             HttpClient http3 = HttpClient.newBuilder().version(HttpClient.Version.HTTP_3).build()) {
            assertEquals(HttpClient.Version.HTTP_2, byDefault.version());
            assertEquals(HttpClient.Version.HTTP_3, http3.version());
        }
    }
}
