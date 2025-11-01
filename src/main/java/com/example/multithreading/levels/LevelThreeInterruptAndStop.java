package com.example.multithreading.levels;

/**
 * =============================
 *  LEVEL 3: Interrupt and Stop
 * =============================
 * Goal:
 * - Learn how to interrupt a running thread safely.
 * - Understand why the old Thread.stop() method is deprecated.
 * - Use {@code interrupt()} and a {@code volatile} flag for graceful termination.
 *
 * Summary:
 * 1️⃣ The worker runs in a loop until interrupted or a stop flag is set.
 * 2️⃣ The main thread sleeps for a short time, then signals interruption.
 * 3️⃣ Demonstrates both interrupt handling and cooperative stop.
 *
 * Run this class and observe how the worker notices the interruption
 * and exits cleanly instead of being forcefully terminated.
 *
 * @author Konstantin Sakhokiia
 * @version 1.0
 */
public class LevelThreeInterruptAndStop {

    /**
     * Worker that periodically checks whether it has been interrupted
     * or whether a stop flag was set.
     */
    static class Worker extends Thread {

        /** Shared flag for cooperative cancellation. */
        private volatile boolean running = true;

        Worker(String name) {
            super(name);
        }

        /**
         * Repeatedly performs work until interrupted or stopped.
         * Demonstrates two ways to end a thread:
         *  - responding to interrupt status
         *  - checking a shared volatile flag
         */
        @Override
        public void run() {
            System.out.println(getName() + " started.");
            try {
                while (running && !isInterrupted()) {
                        System.out.println(getName() + " is working..."); // simulate doing work
                        Thread.sleep(500);
                }
            } catch (InterruptedException e) {
                // sleep() throws when interrupted
                System.out.println(getName() + " was interrupted during sleep.");
            } finally {
                System.out.println(getName() + " exiting gracefully");
            }
        }

        /** Request cooperative stop using a flag. */
        public void stopGracefully() {
            running = false;
        }
    }

    /**
     * Entry point of the program.
     * <p>
     * Starts a worker thread, lets it run briefly, then
     * demonstrates two ways of stopping it:
     * first via {@link Thread#interrupt()}, then via a flag.
     * </p>
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) throws InterruptedException{
        System.out.println("Main thread: Main thread starts.");

        Worker worker1 = new Worker("Worker-Interrupt");
        worker1.start();

        // Let the worker run for a while
        Thread.sleep(2000);

        System.out.println("Main Thread: interrupting worker...");
        worker1.interrupt(); // signal interruption

        worker1.join();
        System.out.println("Main Thread: Worker finish after interrupt.\n");

        // Demonstrate cooperative stop with flag
        Worker worker2 = new Worker("Worker-Flag");
        worker2.start();

        Thread.sleep(2000);
        System.out.println("Main Thread: requesting graceful stop");
        worker2.stopGracefully();

        worker2.join();
        System.out.println("Main Thread: All workers finished. Main thread ends.");
    }
}

