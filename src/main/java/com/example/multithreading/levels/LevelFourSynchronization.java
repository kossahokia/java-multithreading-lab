package com.example.multithreading.levels;

/**
 * =============================
 *  LEVEL 4: Synchronization & Race Condition
 * =============================
 * Goal:
 * - Understand what a race condition is and why synchronization is needed.
 * - Learn to use the {@code synchronized} keyword for thread-safe access.
 * - Observe inconsistent results when threads modify shared data concurrently.
 *
 * Summary:
 * 1️⃣ Two threads increment a shared counter without synchronization → race condition.
 * 2️⃣ Then we fix it using {@code synchronized} and see consistent results.
 * 3️⃣ Demonstrates how locking ensures atomicity and visibility.
 *
 * Run this class several times to see that the first part (no sync)
 * produces inconsistent totals, while the synchronized version always matches.
 *
 * @author Konstantin Sakhokiia
 * @version 1.0
 */
public class LevelFourSynchronization {

    /** Shared counter object accessed by multiple threads. */
    static class Counter {
        private int count = 0;

        /** Increment without synchronization — not thread-safe. */
        public void incrementUnsafe() {
            count++; // not atomic operation
        }

        /** Increment with synchronization — thread-safe. */
        public synchronized void incrementSafe() {
            count++; // atomic under lock
        }

        public int getCount() {
            return count;
        }
    }

    /** Simple worker that increments a shared counter multiple times. */
    static class Worker extends Thread {
        private final Counter counter;
        private final boolean useSync;

        Worker(String name, Counter counter, boolean useSync) {
            super(name);
            this.counter = counter;
            this.useSync = useSync;
        }

        @Override
        public void run() {
            for (int i = 0; i < 1000; i++) {
                if (useSync) {
                    counter.incrementSafe();
                } else {
                    counter.incrementUnsafe();
                }
            }
            System.out.println(getName() + " finished work.");
        }
    }

    /**
     * Entry point of the program.
     * <p>
     * Runs two experiments:
     * <ul>
     *   <li>Without synchronization — race condition occurs.</li>
     *   <li>With synchronization — consistent result.</li>
     * </ul>
     * </p>
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Main thread: Demonstrating race condition...");

        Counter unsafeCounter = new Counter();

        Worker w1 = new Worker("Thread-1", unsafeCounter, false);
        Worker w2 = new Worker("Thread-2", unsafeCounter, false);

        w1.start();
        w2.start();

        w1.join();
        w2.join();

        System.out.println("Final count (no sync): " + unsafeCounter.getCount());
        System.out.println("--------------------------------------");

        Counter safeCounter = new Counter();

        Worker w3 = new Worker("Thread-3", safeCounter, true);
        Worker w4 = new Worker("Thread-4", safeCounter, true);

        w3.start();
        w4.start();

        w3.join();
        w4.join();

        System.out.println("Final count (with sync): " + safeCounter.getCount());
        System.out.println("Main thread: Done.");
    }
}
