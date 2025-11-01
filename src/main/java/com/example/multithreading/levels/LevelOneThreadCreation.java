package com.example.multithreading.levels;

/**
 * =============================
 *  LEVEL 1: Thread Creation
 * =============================
 * Goal:
 * - Learn three basic ways to create and start threads in Java.
 * - Understand the difference between {@link Thread#run()} and {@link Thread#start()}.
 *
 * Summary:
 * 1️⃣ Extending the {@link Thread} class.
 * 2️⃣ Implementing the {@link Runnable} interface.
 * 3️⃣ Using a lambda expression with {@link Runnable}.
 *
 * <p>This example demonstrates that calling {@code run()} directly
 * executes code in the current thread, while {@code start()} creates
 * a new thread of execution handled by the JVM Thread Scheduler.</p>
 *
 * <p>Run this class multiple times to observe how output order varies
 * depending on CPU scheduling and thread timing.</p>
 *
 * @author Konstantin Sakhokiia
 * @version 1.0
 */
public class LevelOneThreadCreation {

    /**
     * Example of creating a thread by extending the {@link Thread} class.
     * <p>
     * Each thread prints its name and a counter value five times,
     * pausing for 500 milliseconds between iterations.
     * </p>
     */
    static class MyThread extends Thread {

        /**
         * Executes the thread's task — printing numbers with delays.
         * Automatically called when {@link #start()} is invoked.
         */
        @Override
        public void run() {
            for (int i = 1; i <= 5; i++) {
                System.out.println(getName() + " → step " + i);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /**
     * Example of creating a thread by implementing the {@link Runnable} interface.
     * <p>
     * This approach allows the class to extend another superclass
     * while still defining a thread task.
     * </p>
     */
    static class MyRunnable implements Runnable {

        /**
         * Prints the current thread name and a counter value five times,
         * pausing for 700 milliseconds between iterations.
         */
        @Override
        public void run() {
            for (int i = 1; i <= 5; i++) {
                System.out.println(Thread.currentThread().getName() + " → step " + i);
                try {
                    Thread.sleep(700);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /**
     * Entry point of the program.
     * <p>
     * Demonstrates three techniques for starting threads and how
     * they execute concurrently with the main thread.
     * </p>
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        System.out.println("Main Thread: " + Thread.currentThread().getName());

        // 1. Thread subclass
        Thread t1 = new MyThread();
        t1.setName("Thread-1");

        // 2. Runnable implementation
        Thread t2 = new Thread(new MyRunnable(), "Thread-2");

        // 3. Lambda-based Runnable
        Thread t3 = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println(Thread.currentThread().getName() + " → step " + i);
                try {
                    Thread.sleep(600);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }, "Thread-3");

        // Start all threads (asynchronous execution)
        t1.start();
        t2.start();
        t3.start();

        System.out.println("Main Thread: Main thread resumes and ends.");
    }
}
