package com.ivan.parallelprogramming.lab2;

class DualSynchronizedCounter {
    private int counter1 = 0;
    private int counter2 = 0;
    private final Object lock1 = new Object();
    private final Object lock2 = new Object();

    public void increment1() throws InterruptedException {
        synchronized (lock1) {
            int a;
            Thread.sleep(150);
            a = counter1;
            a++;
            counter1 = a;
        }
    }

    public void decrement1() throws InterruptedException {
        synchronized (lock1) {
            int a;
            Thread.sleep(100);
            a = counter1;
            a--;
            counter1 = a;
        }
    }

    public void increment2() throws InterruptedException {
        synchronized (lock2) {
            int a;
            Thread.sleep(150);
            a = counter2;
            a++;
            counter2 = a;
        }
    }

    public void decrement2() throws InterruptedException {
        synchronized (lock2) {
            int a;
            Thread.sleep(100);
            a = counter2;
            a--;
            counter2 = a;
        }
    }

    public int value1() {
        synchronized (lock1) {
            return counter1;
        }
    }

    public int value2() {
        synchronized (lock2) {
            return counter2;
        }
    }
}
