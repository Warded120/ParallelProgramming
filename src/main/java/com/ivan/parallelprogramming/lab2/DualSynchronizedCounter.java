package com.ivan.parallelprogramming.lab2;

class DualSynchronizedCounter {
    private Integer counter1 = 0;
    private Integer counter2 = 0;
    private final Object lock1 = new Object();
    private final Object lock2 = new Object();

    public void increment1() throws InterruptedException {
        Thread.sleep(150);
        synchronized (lock1) {
            int a;
            a = counter1;
            a++;
            counter1 = a;
        }
    }

    public void decrement1() throws InterruptedException {
        Thread.sleep(150);
        synchronized (lock1) {
            int a;
            a = counter1;
            a--;
            counter1 = a;
        }
    }

    public void increment2() throws InterruptedException {
        Thread.sleep(133);
        synchronized (lock2) {
            int a;
            a = counter2;
            a++;
            counter2 = a;
        }
    }

    public void decrement2() throws InterruptedException {
        Thread.sleep(100);
        synchronized (lock2) {
            int a;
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
