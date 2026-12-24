package com.org.java23;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicBoolean;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Structured concurrency: a preview API since Java 21 and still one in Java 27 (seventh preview, JEP 533),
 * so it needs --enable-preview and can change. These tests use the Java 27 form,
 * StructuredTaskScope.open(Joiner).
 *
 * Since Java 25 the old ShutdownOnFailure / ShutdownOnSuccess inner classes are replaced
 * by factory methods on StructuredTaskScope.Joiner. In Java 27 a failed join() throws
 * java.util.concurrent.ExecutionException (was StructuredTaskScope.FailedException), and
 * awaitAll() is gone: allUntil(_ -> false) waits for every subtask and never throws.
 *   - Joiner.allSuccessfulOrThrow()  — all tasks must succeed, collect results
 *   - Joiner.awaitAllSuccessfulOrThrow() — all must succeed, discard results (Void)
 *   - Joiner.anySuccessfulOrThrow()  — first success wins
 *   - Joiner.allUntil(_ -> false)    — wait for all, ignore failures
 */
@DisplayName("Structured Concurrency (Java 27 preview API)")
class StructuredConcurrencyTest {

    // -----------------------------------------------------------------------
    // allSuccessfulOrThrow — all tasks must succeed; result is List<T>
    // -----------------------------------------------------------------------

    @Test
    @DisplayName("allSuccessfulOrThrow: both subtasks succeed, results are available")
    void allSuccessfulOrThrowBothSucceed() throws Exception {
        try (var scope = StructuredTaskScope.open(StructuredTaskScope.Joiner.<String>allSuccessfulOrThrow())) {
            var task1 = scope.<String>fork(() -> "result1");
            var task2 = scope.<String>fork(() -> "result2");
            List<String> results = scope.join();
            assertTrue(results.contains("result1"));
            assertTrue(results.contains("result2"));
            assertEquals(StructuredTaskScope.Subtask.State.SUCCESS, task1.state());
            assertEquals(StructuredTaskScope.Subtask.State.SUCCESS, task2.state());
        }
    }

    @Test
    @DisplayName("allSuccessfulOrThrow: forked Subtask.get() returns the computed value")
    void allSuccessfulOrThrowSubtaskGet() throws Exception {
        try (var scope = StructuredTaskScope.open(StructuredTaskScope.Joiner.<Integer>allSuccessfulOrThrow())) {
            var task = scope.<Integer>fork(() -> 42);
            scope.join();
            assertEquals(42, task.get());
        }
    }

    @Test
    @DisplayName("allSuccessfulOrThrow: when one subtask throws, join() throws ExecutionException")
    void allSuccessfulOrThrowOneTaskFails() {
        assertThrows(ExecutionException.class, () -> {
            try (var scope = StructuredTaskScope.open(StructuredTaskScope.Joiner.<String>allSuccessfulOrThrow())) {
                scope.<String>fork(() -> { throw new RuntimeException("deliberate failure"); });
                scope.<String>fork(() -> {
                    Thread.sleep(100);
                    return "ok";
                });
                scope.join(); // throws ExecutionException
            }
        });
    }

    @Test
    @DisplayName("allUntil(_ -> false): a failing subtask has state FAILED and keeps its exception")
    void subtaskStateFailedOnException() throws Exception {
        try (var scope = StructuredTaskScope.open(StructuredTaskScope.Joiner.<String>allUntil(_ -> false))) {
            var failing = scope.<String>fork(() -> { throw new RuntimeException("error"); });
            scope.join(); // allUntil(_ -> false) never cancels or throws, just waits
            assertEquals(StructuredTaskScope.Subtask.State.FAILED, failing.state());
            assertNotNull(failing.exception());
            assertEquals("error", failing.exception().getMessage());
        }
    }

    // -----------------------------------------------------------------------
    // anySuccessfulOrThrow — first success wins
    // -----------------------------------------------------------------------

    @Test
    @DisplayName("anySuccessfulOrThrow: returns the first successful result and cancels the rest")
    void anySuccessfulOrThrowFirstWins() throws Exception {
        var started = new CountDownLatch(1);
        var slowWasInterrupted = new AtomicBoolean(false);
        try (var scope = StructuredTaskScope.open(StructuredTaskScope.Joiner.<String>anySuccessfulOrThrow())) {
            var slow = scope.<String>fork(() -> {
                try {
                    started.countDown();
                    new CountDownLatch(1).await(); // never counted down: only cancellation ends this task
                    return "slow";
                } catch (InterruptedException e) {
                    slowWasInterrupted.set(true);
                    throw e;
                }
            });
            scope.<String>fork(() -> {
                started.await(); // finish only once the slow task is running
                return "fast";
            });
            assertEquals("fast", scope.join());
            assertEquals(StructuredTaskScope.Subtask.State.UNAVAILABLE, slow.state()); // no result: it was cancelled
        } // close() waits for the cancelled task to end
        assertTrue(slowWasInterrupted.get(), "the losing task must be interrupted");
    }

    @Test
    @DisplayName("anySuccessfulOrThrow: when all subtasks fail, join() throws ExecutionException")
    void anySuccessfulOrThrowAllFail() {
        assertThrows(ExecutionException.class, () -> {
            try (var scope = StructuredTaskScope.open(StructuredTaskScope.Joiner.<String>anySuccessfulOrThrow())) {
                scope.<String>fork(() -> { throw new RuntimeException("fail1"); });
                scope.<String>fork(() -> { throw new RuntimeException("fail2"); });
                scope.join();
            }
        });
    }

    // -----------------------------------------------------------------------
    // awaitAllSuccessfulOrThrow — all must succeed, Void result
    // -----------------------------------------------------------------------

    @Test
    @DisplayName("awaitAllSuccessfulOrThrow: multiple void tasks complete successfully")
    void awaitAllSuccessfulOrThrowMultipleVoid() throws Exception {
        var counter = new java.util.concurrent.atomic.AtomicInteger(0);
        try (var scope = StructuredTaskScope.open(StructuredTaskScope.Joiner.<Void>awaitAllSuccessfulOrThrow())) {
            scope.<Void>fork(() -> { counter.incrementAndGet(); return null; });
            scope.<Void>fork(() -> { counter.incrementAndGet(); return null; });
            scope.<Void>fork(() -> { counter.incrementAndGet(); return null; });
            scope.join();
        }
        assertEquals(3, counter.get());
    }

    // -----------------------------------------------------------------------
    // allUntil(_ -> false) — tolerant joiner: waits for all regardless of outcome
    // -----------------------------------------------------------------------

    @Test
    @DisplayName("allUntil(_ -> false): completes even when some tasks fail")
    void awaitAllToleratesFailures() throws Exception {
        var success = new AtomicBoolean(false);
        try (var scope = StructuredTaskScope.open(StructuredTaskScope.Joiner.<String>allUntil(_ -> false))) {
            scope.<String>fork(() -> { throw new RuntimeException("boom"); });
            scope.<String>fork(() -> { success.set(true); return "ok"; });
            scope.join(); // returns the list of subtasks, does not throw
        }
        assertTrue(success.get(), "The successful task should have run to completion");
    }

    // -----------------------------------------------------------------------
    // Nested scopes
    // -----------------------------------------------------------------------

    @Test
    @DisplayName("Nested StructuredTaskScopes complete inner scope before outer proceeds")
    void nestedScopes() throws Exception {
        try (var outer = StructuredTaskScope.open(StructuredTaskScope.Joiner.<Integer>allSuccessfulOrThrow())) {
            var outerTask = outer.<Integer>fork(() -> {
                try (var inner = StructuredTaskScope.open(StructuredTaskScope.Joiner.<Integer>allSuccessfulOrThrow())) {
                    var a = inner.<Integer>fork(() -> 10);
                    var b = inner.<Integer>fork(() -> 20);
                    inner.join(); // inner must complete before outer task returns
                    return a.get() + b.get();
                }
            });
            outer.join();
            assertEquals(30, outerTask.get());
        }
    }

    // -----------------------------------------------------------------------
    // Aggregating multiple results
    // -----------------------------------------------------------------------

    @Test
    @DisplayName("allSuccessfulOrThrow aggregates results from five subtasks")
    void aggregateMultipleSubtasks() throws Exception {
        try (var scope = StructuredTaskScope.open(StructuredTaskScope.Joiner.<Integer>allSuccessfulOrThrow())) {
            var tasks = List.of(
                    scope.<Integer>fork(() -> 1),
                    scope.<Integer>fork(() -> 2),
                    scope.<Integer>fork(() -> 3),
                    scope.<Integer>fork(() -> 4),
                    scope.<Integer>fork(() -> 5)
            );
            scope.join();
            int sum = tasks.stream().mapToInt(StructuredTaskScope.Subtask::get).sum();
            assertEquals(15, sum);
        }
    }

    @Test
    @DisplayName("fork() runs each subtask on a new virtual thread")
    void subtaskCompletesOnVirtualThread() throws Exception {
        try (var scope = StructuredTaskScope.open(StructuredTaskScope.Joiner.<Boolean>allSuccessfulOrThrow())) {
            var task = scope.<Boolean>fork(() -> Thread.currentThread().isVirtual());
            scope.join();
            assertTrue(task.get());
        }
    }

    // -----------------------------------------------------------------------
    // ExecutionException carries the original cause
    // -----------------------------------------------------------------------

    @Test
    @DisplayName("ExecutionException wraps the original exception as its cause")
    void executionExceptionCause() {
        ExecutionException ex = assertThrows(
                ExecutionException.class, () -> {
                    try (var scope = StructuredTaskScope.open(StructuredTaskScope.Joiner.<String>allSuccessfulOrThrow())) {
                        scope.<String>fork(() -> { throw new IllegalStateException("root cause"); });
                        scope.join();
                    }
                });
        assertNotNull(ex.getCause(), "ExecutionException must have a cause");
        assertInstanceOf(IllegalStateException.class, ex.getCause());
        assertEquals("root cause", ex.getCause().getMessage());
    }
}
