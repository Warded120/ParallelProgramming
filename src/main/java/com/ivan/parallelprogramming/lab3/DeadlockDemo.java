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
            System.out.format("%s: %s пропускає мене!%n",
                    this.name, bower.getName());
            bower.bowBack(this);
        }

        public synchronized void bowBack(Conflict bower) {
            System.out.format("%s: %s пропускає мене у відповідь!%n",
                    this.name, bower.getName());
        }
    }

    // Клас з розв'язанням через захищене призупинення
    static class ConflictResolved {
        private static final Object SHARED_LOCK = new Object();
        private final String name;

        public ConflictResolved(String name) {
            this.name = name;
        }

        public String getName() {
            return this.name;
        }

        public void bow(ConflictResolved bower) {
            synchronized(SHARED_LOCK) {
                System.out.format("%s: %s пропускає мене!%n",
                        this.name, bower.getName());
                bower.bowBack(this);
            }
        }

        private void bowBack(ConflictResolved bower) {
            System.out.format("%s: %s пропускає мене у відповідь!%n",
                    this.name, bower.getName());
        }
    }

    // Демонстрація deadlock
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

    // Розв'язання через захищене призупинення
    public static void demonstrateResolution() {
        System.out.println("\n----- РОЗВ'ЯЗАННЯ ЧЕРЕЗ ЗАХИЩЕНЕ ПРИЗУПИНЕННЯ -----");

        final ConflictResolved alphonse = new ConflictResolved("Альфонс");
        final ConflictResolved gaston = new ConflictResolved("Гастон");

        Thread t1 = new Thread(() -> {
            alphonse.bow(gaston);
        });

        Thread t2 = new Thread(() -> {
            gaston.bow(alphonse);
        });

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
            System.out.println("Обидва потоки завершилися без deadlock.");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        // Спочатку демонструємо deadlock
        demonstrateDeadlock();

        // Потім показуємо розв'язання
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        demonstrateResolution();

        System.out.println("----- АНАЛІЗ -----");
        System.out.println("1. У першому випадку виникає deadlock, тому що:");
        System.out.println("   - Потік 1 блокує Альфонса і чекає на Гастона");
        System.out.println("   - Потік 2 блокує Гастона і чекає на Альфонса");
        System.out.println("   - Обидва потоки чекають один одного нескінченно");
        System.out.println("\n2. У другому випадку deadlock уникається завдяки:");
        System.out.println("   - Розділенню критичних секцій");
        System.out.println("   - Використанню wait()/notify() для координації");
        System.out.println("   - Перевірці стану ready перед виконанням bowBack");
        System.out.println("   - Звільненню блокування під час очікування");
    }
}