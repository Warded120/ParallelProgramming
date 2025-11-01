package com.ivan.parallelprogramming.lab3;

public class DeadlockDemo {
    static class Conflict {
        private final String name;

        public Conflict(String name) {
            this.name = name;
        }

        public String getName() {
            return this.name;
        }

        public synchronized void bow(Conflict bower) {
            System.out.format("%s: %s пропускає мене!%n", this.name, bower.getName());
            bower.bowBack(this);
        }

        public synchronized void bowBack(Conflict bower) {
            System.out.format("%s: %s пропускає мене у відповідь!%n", this.name, bower.getName());
        }
    }

    static class ConflictSafe {
        private final String name;
        private boolean isBusy = false;

        public ConflictSafe(String name) {
            this.name = name;
        }

        public String getName() {
            return this.name;
        }

        public synchronized void bow(ConflictSafe bower) {
            // Mark as busy
            isBusy = true;
            System.out.format("%s: %s пропускає мене!%n", this.name, bower.getName());

            // Check if the other is busy
            if (bower.isBusy) {
                System.out.println("Deadlock detected! " + this.name + " is releasing the lock...");
                // Release the lock and wait
                try {
                    wait(100); // Wait for 100ms
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }

            bower.bowBack(this);
            isBusy = false; // Mark as not busy
            notifyAll(); // Notify waiting threads
        }

        public synchronized void bowBack(ConflictSafe bower) {
            System.out.format("%s: %s пропускає мене у відповідь!%n", this.name, bower.getName());
        }
    }

    public static void main(String[] args) {
        // 1. Demonstrate deadlock
        System.out.println("=== Deadlock Demonstration ===");
        final Conflict bower1 = new Conflict("bower1");
        final Conflict bower2 = new Conflict("bower2");

        new Thread(() -> bower1.bow(bower2)).start();
        new Thread(() -> bower2.bow(bower1)).start();

        // Wait for deadlock to occur and then interrupt
        try {
            Thread.sleep(2000);
            System.out.println("\n=== Resolving Deadlock with Safe Suspension ===");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // 2. Demonstrate Safe suspension solution
        final ConflictSafe alphonseSafe = new ConflictSafe("bower1 (Safe)");
        final ConflictSafe gastonSafe = new ConflictSafe("bower2 (Safe)");

        new Thread(() -> alphonseSafe.bow(gastonSafe)).start();
        new Thread(() -> gastonSafe.bow(alphonseSafe)).start();
    }
}
