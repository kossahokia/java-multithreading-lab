package com.example.multithreading.levels;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

/**
 * =============================
 *  LEVEL 5: ExecutorService & Thread Pool
 * =============================
 * Goal:
 * - Learn how to manage threads using {@link ExecutorService}.
 * - Understand how thread pools improve performance and resource management.
 * - Explore the difference between {@link Runnable} and {@link Callable}.
 *
 * Summary:
 * 1️⃣ Use a fixed thread pool to execute multiple tasks concurrently.
 * 2️⃣ Submit {@link Runnable} tasks (no return value) and {@link Callable} tasks (with result).
 * 3️⃣ Demonstrate how to retrieve results using {@link Future}.
 * 4️⃣ Show proper shutdown of the executor using {@link ExecutorService#shutdown()} and {@link ExecutorService#awaitTermination(long, TimeUnit)}.
 *
 * <p>Run this class and observe how a limited number of threads process
 * many submitted tasks concurrently from a thread pool.</p>
 *
 * @author Konstantin Sakhokiia
 * @version 1.0
 */
public class LevelFiveExecutorService {

    /**
     * Simple task implementing {@link Runnable} (no result returned).
     */
    static class PrintTask implements Runnable {
        private final int taskId;

        PrintTask(int taskId) {
            this.taskId = taskId;
        }

        @Override
        public void run() {
            System.out.println(Thread.currentThread().getName() + " is executing Runnable task #" + taskId);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt(); // reset interrupt status
                System.out.println("Task #" + taskId + " was interrupted.");
            }
        }
    }

    /**
     * Simple task implementing {@link Callable} that returns a result.
     */
    static class SquareCalculator implements Callable<Integer> {
        private final int number;

        SquareCalculator(int number) {
            this.number = number;
        }

        @Override
        public Integer call() throws Exception {
            System.out.println(Thread.currentThread().getName() + " is calculating square of " + number);
            Thread.sleep(300);
            return number * number;
        }
    }

    /**
     * Entry point of the program.
     * <p>
     * Demonstrates how to use a thread pool for parallel execution of tasks
     * and how to handle both {@link Runnable} and {@link Callable} tasks.
     * </p>
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        System.out.println("Main thread: starting ExecutorService demo...");

        // Create a fixed-size thread pool with 3 threads
        try (ExecutorService executor = Executors.newFixedThreadPool(3)) {

            // Submit Runnable tasks (fire-and-forget)
            for (int i = 1; i <= 6; i++) {
                executor.submit(new PrintTask(i));
            }

            // Submit Callable tasks (return results)
            List<Future<Integer>> futures = new ArrayList<>();
            for (int i = 1; i <= 5; i++) {
                futures.add(executor.submit(new SquareCalculator(i)));
            }

            // Retrieve results from Callable tasks
            for (Future<Integer> future : futures) {
                try {
                    Integer result = future.get(); // blocks until result is available
                    System.out.println("Result received: " + result);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.out.println("Main thread was interrupted while waiting for results.");
                } catch (ExecutionException e) {
                    System.out.println("Error during task execution: " + e.getMessage());
                }
            }

            // Shut down the executor gracefully
            executor.shutdown();
            System.out.println("Main thread: shutdown initiated...");

            try {
                if (!executor.awaitTermination(3, TimeUnit.SECONDS)) {
                    System.out.println("Forcing shutdown...");
                    executor.shutdownNow();
                }
            } catch (InterruptedException e) {
                executor.shutdownNow();
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("Main thread: all tasks completed, program ends.");
    }
}
