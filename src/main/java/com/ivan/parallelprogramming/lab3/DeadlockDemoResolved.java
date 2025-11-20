package com.ivan.parallelprogramming.lab3;

public class DeadlockDemoResolved {

    static class ConflictResolved {
        private final String name;
        private static boolean busy = false;
        private static int stage = 0; // 0 = A починає, 1 = B відповідає, 2 = B починає, 3 = A відповідає

        public ConflictResolved(String name) {
            this.name = name;
        }

        public String getName() {
            return this.name;
        }

        public synchronized void bow(ConflictResolved bower) {
            try {
                while (busy) {
                    //wait();
                }

                busy = true;
                System.out.format("%s: %s пропускає мене!%n", this.name, bower.getName());
                Thread.sleep(150);

                bower.bowBack(this);

                busy = false;
                stage++;
                notifyAll();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

        }

        public synchronized void bowBack(ConflictResolved bower) throws InterruptedException {
            System.out.format("%s: %s пропускає мене у відповідь!%n", this.name, bower.getName());
            Thread.sleep(150);
            stage++;
            notifyAll();
        }
    }

    public static void main(String[] args) {
        ConflictResolved alphonse = new ConflictResolved("Альфонс");
        ConflictResolved gaston = new ConflictResolved("Гастон");

        Thread t1 = new Thread(() -> alphonse.bow(gaston));
        Thread t2 = new Thread(() -> {
            try {
                gaston.bow(alphonse);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        t1.start();
        t2.start();
    }
}