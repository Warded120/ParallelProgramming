package com.ivan.parallelprogramming.lab2;

import java.util.Scanner;

public class SynchronizationDemo {
    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);
        var i = 1;
        while (i != 0) {
            System.out.print("Select test to run (1-4, 0-end): ");
            i = sc.nextInt();

            switch (i) {
                case 1 -> test1();
                case 2 -> test2();
                case 3 -> test3();
                case 4 -> test4();
            }
        }
    }

    private static void test1() {
        // Test 1: Unsynchronized Counter
        System.out.println("Test 1: Unsynchronized Counter");
        Counter counter = new Counter();

        Thread thread1 = new Thread(() -> {
            try {
                for (int i = 0; i < 5; i++) {
                    counter.increment();
                    System.out.println("Thread 1 - Counter value: " + counter.value());
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        Thread thread2 = new Thread(() -> {
            try {
                for (int i = 0; i < 5; i++) {
                    counter.increment();
                    System.out.println("Thread 2 - Counter value: " + counter.value());
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        thread1.start();
        thread2.start();

        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private static void test2() {
        // Test 1: Unsynchronized Counter with Decrement
        System.out.println("\nTest 2: Unsynchronized Counter with Decrement");
        Counter counter2 = new Counter();

        Thread thread3 = new Thread(() -> {
            try {
                for (int i = 0; i < 5; i++) {
                    counter2.decrement();
                    System.out.println("Thread 3 - Counter value: " + counter2.value());
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        Thread thread4 = new Thread(() -> {
            try {
                for (int i = 0; i < 5; i++) {
                    counter2.decrement();
                    System.out.println("Thread 4 - Counter value: " + counter2.value());
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        thread3.start();
        thread4.start();

        try {
            thread3.join();
            thread4.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private static void test3() {
        // Test 3: Synchronized Counter
        System.out.println("\nTest 3: Synchronized Counter");
        SynchronizedCounter syncCounter = new SynchronizedCounter();

        Thread thread5 = new Thread(() -> {
            try {
                for (int i = 0; i < 5; i++) {
                    syncCounter.increment();
                    System.out.println("Thread 5 - Synchronized Counter value: " + syncCounter.value());
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        Thread thread6 = new Thread(() -> {
            try {
                for (int i = 0; i < 5; i++) {
                    syncCounter.increment();
                    System.out.println("Thread 6 - Synchronized Counter value: " + syncCounter.value());
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        thread5.start();
        thread6.start();

        try {
            thread5.join();
            thread6.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private static void test4() throws InterruptedException {
        // Test 4: Dual Counter with synchronized blocks
        System.out.println("\nTest 4: Dual Counter with synchronized blocks");
        DualSynchronizedCounter dualSynchronizedCounter = new DualSynchronizedCounter();

        Thread thread7 = new Thread(() -> {
            try {
                for (int i = 0; i < 5; i++) {
                    dualSynchronizedCounter.increment1();
                    dualSynchronizedCounter.increment2();
                    int c1 = dualSynchronizedCounter.value1();
                    int c2 = dualSynchronizedCounter.value2();
                    System.out.println("Thread 8 - Counter1: " + c1 +
                            ", Counter2: " + c2);
                    Thread.sleep(100);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        Thread thread8 = new Thread(() -> {
            try {
                for (int i = 0; i < 5; i++) {
                    Thread.sleep(150);
                    dualSynchronizedCounter.increment1();
                    dualSynchronizedCounter.increment2();
                    int c1 = dualSynchronizedCounter.value1();
                    int c2 = dualSynchronizedCounter.value2();
                    System.out.println("Thread 8 - Counter1: " + c1 +
                            ", Counter2: " + c2);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        thread7.start();
        thread8.start();

        try {
            thread7.join();
            thread8.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
