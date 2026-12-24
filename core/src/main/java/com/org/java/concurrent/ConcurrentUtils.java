package com.org.java.concurrent;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * @author Himansu Nayak
 */
public class ConcurrentUtils {

    /** Lets submitted tasks finish (up to 60 seconds), then interrupts whatever is still running. */
    public static void stop(ExecutorService executor) {
        executor.shutdown(); // no new tasks; queued ones still run
        try {
            if (!executor.awaitTermination(60, TimeUnit.SECONDS)) {
                System.err.println("killing non-finished tasks");
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt(); // tell the caller that we were interrupted
        }
    }

}
