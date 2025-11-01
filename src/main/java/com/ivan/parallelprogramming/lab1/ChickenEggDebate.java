package com.ivan.parallelprogramming.lab1;

public class ChickenEggDebate {
    static class ChickenThread extends Thread {
        public void run() {
            try {
                for (int i = 0; i < 5; i++) {
                    System.out.println("Chicken is first");
                    Thread.sleep(1000);
                }
            } catch (InterruptedException e) {
                System.out.println("Chicken thread has been interrupted");
            }
        }
    }

    static class EggThread implements Runnable {
        public void run() {
            try {
                for (int i = 0; i < 5; i++) {
                    System.out.println("Egg is first");
                    Thread.sleep(1000);
                }
            } catch (InterruptedException e) {
                System.out.println("Egg thread has been interrupted");
            }
        }
    }
}
