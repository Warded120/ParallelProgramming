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
        private final String name;
        private boolean ready = true;

        public ConflictResolved(String name) {
            this.name = name;
        }

        public String getName() {
            return this.name;
        }

        public void bow(ConflictResolved bower) {
            synchronized(this) {
                System.out.format("%s: %s пропускає мене!%n",
                        this.name, bower.getName());
            }

            // Захищене призупинення: чекаємо поки інший об'єкт буде готовий
            synchronized(bower) {
                while (!bower.ready) {
                    try {
                        System.out.format("%s: чекаю на %s...%n",
                                this.name, bower.getName());
                        bower.wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
                bower.bowBack(this);
            }
        }

        private void bowBack(ConflictResolved bower) {
            ready = false;
            System.out.format("%s: %s пропускає мене у відповідь!%n",
                    this.name, bower.getName());
            ready = true;
            notifyAll();
        }
    }

    // Демонстрація deadlock
    public static void demonstrateDeadlock() {
        System.out.println("----- ДЕМОНСТРАЦІЯ DEADLOCK -----");

        final Conflict alphonse = new Conflict("Альфонс");
        final Conflict gaston = new Conflict("Гастон");

        Thread t1 = new Thread(() -> {
            alphonse.bow(gaston);
        });

        Thread t2 = new Thread(() -> {
            gaston.bow(alphonse);
        });

        t1.start();
        t2.start();

        // Чекаємо 3 секунди, щоб побачити deadlock
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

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