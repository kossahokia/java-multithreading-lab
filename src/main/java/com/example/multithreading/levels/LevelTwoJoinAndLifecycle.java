package com.example.multithreading.levels;

/**
 * =============================
 *  LEVEL 2: Thread Lifecycle
 * =============================
 * Goal:
 * - Learn how to wait for threads to finish using {@link Thread#join()}.
 * - Understand thread lifecycle and blocking behavior.
 *
 * Summary:
 * 1️⃣ The main thread starts multiple child threads.
 * 2️⃣ Using join(), we wait for each to complete before continuing.
 * 3️⃣ Demonstrates how join() ensures execution order.
 *
 * Run this class and observe that the main thread
 * waits until all child threads complete their tasks.
 *
 * @author Konstantin Sakhokiia
 * @version 1.0
 */
public class LevelTwoJoinAndLifecycle {

    /**
     * A simple worker thread that performs a short repetitive task
     * and sleeps between iterations to simulate processing time.
     */
    static class Worker extends Thread {
        private final int delay;

        /**
         * Constructs a worker with a given name and delay time.
         *
         * @param name  the thread name
         * @param delay delay in milliseconds between steps
         */
        Worker(String name, int delay) {
            super(name);
            this.delay = delay;
        }

        /**
         * Prints the thread name and step number three times,
         * pausing for the specified delay between iterations.
         */
        public void run() {
            System.out.println(getName() + " started.");
            for (int i = 1; i <= 3; i++) {
                System.out.println(getName() + " → step " + i);
                try {
                    Thread.sleep(delay);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            System.out.println(getName() + " finished");
        }
    }

    /**
     * Entry point of the program.
     * <p>
     * Starts three worker threads and uses {@link Thread#join()} to ensure
     * the main thread waits until all workers have completed their work.
     * </p>
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        System.out.println("Main Thread: Main thread starts ");

        Worker t1 = new Worker("Worker-1", 500);
        Worker t2 = new Worker("Worker-2", 700);
        Worker t3 = new Worker("Worker-3", 900);

        // Start all threads
        t1.start();
        t2.start();
        t3.start();

        // Wait for all threads to finish before continuing
        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Main Thread: All workers finished. Main thread resumes and ends.");
    }
}
