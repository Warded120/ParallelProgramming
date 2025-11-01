package com.ivan.parallelprogramming.lab1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LabsApplication {

    public static void main(String[] args) throws InterruptedException {
        SpringApplication.run(LabsApplication.class, args);

        // Thread
        ChickenEggDebate.ChickenThread chickenThread = new ChickenEggDebate.ChickenThread();
        chickenThread.setName("Chicken Thread");

        // Runnable
        Thread eggThread = new Thread(new ChickenEggDebate.EggThread(), "Egg Thread");

        System.out.println("Chicken Thread ID: " + chickenThread.getId());
        System.out.println("Chicken Thread name: " + chickenThread.getName());
        System.out.println("Egg Thread ID: " + eggThread.getId());
        System.out.println("Egg Thread name: " + eggThread.getName());

        Thread.sleep(1000);
        System.out.println("\n---------- Start ----------");
        chickenThread.start();
        eggThread.start();

        try {
            chickenThread.join();
            eggThread.join();

            System.out.println("End");
        } catch (InterruptedException e) {
            System.out.println("Main Thread has been interrupted");
        }
    }
}
