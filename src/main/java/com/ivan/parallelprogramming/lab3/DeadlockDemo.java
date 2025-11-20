package com.ivan.parallelprogramming.lab3;

import java.util.concurrent.atomic.AtomicBoolean;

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
            System.out.format("%s: %s пропускає мене!%n",
                    this.name, bower.getName());
            bower.bowBack(this);
        }

        public synchronized void bowBack(Conflict bower) {
            System.out.format("%s: %s пропускає мене у відповідь!%n",
                    this.name, bower.getName());
        }
    }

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
                while (!((stage == 0 && this.name.equals("A")) || (stage == 2 && this.name.equals("B")))) {
                    wait();
                }

                busy = true;
                System.out.format("%s: пропускає мене %s!%n", this.name, bower.getName());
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

    public static void demonstrateDeadlock() {
        System.out.println("----- ДЕМОНСТРАЦІЯ DEADLOCK -----");

        final Conflict alphonse = new Conflict("Альфонс");
        final Conflict gaston = new Conflict("Гастон");

        Thread t1 = new Thread(() -> alphonse.bow(gaston));
        Thread t2 = new Thread(() -> gaston.bow(alphonse));

        t1.setDaemon(true);
        t2.setDaemon(true);

        t1.start();
        t2.start();

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        //Optional
        t1.interrupt();
        t2.interrupt();
    }

    public static void demonstrateResolution() {
        System.out.println("\n----- РОЗВ'ЯЗАННЯ ЧЕРЕЗ ЗАХИЩЕНЕ ПРИЗУПИНЕННЯ -----");

        Conflict conflict1 = new Conflict("A");
        Conflict conflict2 = new Conflict("B");

        Thread t1 = new Thread(() -> conflict1.bow(conflict2));
        Thread t2 = new Thread(() -> {
            try {
                conflict2.bow(conflict1);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        t1.start();
        t2.start();
    }

    public static void main(String[] args) {
        //demonstrateDeadlock();

//        try {
//            Thread.sleep(1000);
//        } catch (InterruptedException e) {
//            e.printStackTrace();
//        }

        demonstrateResolution();

//        System.out.println("----- АНАЛІЗ -----");
//        System.out.println("1. У першому випадку виникає deadlock, тому що:");
//        System.out.println("   - Потік 1 блокує Альфонса і чекає на Гастона");
//        System.out.println("   - Потік 2 блокує Гастона і чекає на Альфонса");
//        System.out.println("   - Обидва потоки чекають один одного нескінченно");
//        System.out.println("\n2. У другому випадку deadlock уникається завдяки:");
//        System.out.println("   - Розділенню критичних секцій");
//        System.out.println("   - Використанню wait()/notify() для координації");
//        System.out.println("   - Перевірці стану ready перед виконанням bowBack");
//        System.out.println("   - Звільненню блокування під час очікування");
    }
}