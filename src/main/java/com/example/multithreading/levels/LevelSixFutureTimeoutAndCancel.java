package com.example.multithreading.levels;

import java.util.concurrent.*;

/**
 * =============================
 * LEVEL 6: Future Timeout and Cancellation
 * =============================
 * Goal:
 * - Understand blocking behavior of {@link Future#get()}.
 * - Learn to use timeouts with {@link Future#get(long, TimeUnit)}.
 * - Explore task cancellation with {@link Future#cancel(boolean)}.
 * <p>
 * Summary:
 * 1️⃣ A long-running task simulates heavy computation.
 * 2️⃣ Demonstrates how {@code get()} blocks until the task completes.
 * 3️⃣ Shows how to avoid indefinite blocking with timeout.
 * 4️⃣ Demonstrates how to cancel a running task gracefully.
 *
 * <p>Run this class to see how different Future operations behave
 * under normal completion, timeout, and cancellation scenarios.</p>
 *
 * @author Konstantin Sakhokiia
 * @version 1.0
 */
public class LevelSixFutureTimeoutAndCancel {

    /**
     * Long-running task that simulates heavy computation.
     */
    static class LongTask implements Callable<String> {

        private final int duration;

        LongTask(int durationSeconds) {
            this.duration = durationSeconds;
        }

        @Override
        public String call() throws Exception {
            System.out.println(Thread.currentThread().getName() +
                " started long task for " + duration + "s");
            try {
                for (int i = 1; i <= duration; i++) {
                    Thread.sleep(1000);
                    System.out.println(Thread.currentThread().getName() + " → working... " + i + "s");
                }
            } catch (InterruptedException e) {
                System.out.println(Thread.currentThread().getName() + " was interrupted!");
                return "Interrupted before completion";
            }
            return "Completed successfully after " + duration + "s";
        }
    }

    /**
     * Entry point of the program.
     * <p>
     * Demonstrates Future blocking, timeout, and cancellation.
     * </p>
     */
    public static void main(String[] args) {
        System.out.println("Main Thread: starting Future timeout demo...");

        try (ExecutorService executor = Executors.newSingleThreadExecutor()) {

            // Submit a long-running task (5 seconds)
            Future<String> future = executor.submit(new LongTask(5));

            try {
                System.out.println("Main Thread: waiting with timeout of 2 seconds...");
                String result = future.get(2, TimeUnit.SECONDS); // wait max 2 seconds
                System.out.println("Result: " + result);
            } catch (TimeoutException e) {
                System.out.println("Timeout! Task took too long — cancelling it...");
                future.cancel(true); // attempt to interrupt the task
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Main Thread interrupted while waiting.");
            } catch (ExecutionException e) {
                System.out.println("Error during task execution: " + e.getMessage());
            }

            // Wait briefly to observe cancellation effect
            try {
                Thread.sleep(2000);
            } catch (InterruptedException ignored) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.println("Main Thread: demo finished.");
    }
}
