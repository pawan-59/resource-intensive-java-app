package com.example;

import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) {
        System.out.println("Starting resource-intensive application...");

        // Consume memory
        List<byte[]> memoryHog = new ArrayList<>();
        for (int i = 0; i < 256; i++) {
            memoryHog.add(new byte[1024 * 1024]); // Allocate 256MB of memory
        }

        // Consume CPU
        for (int i = 0; i < 20; i++) {
            long start = System.currentTimeMillis();
            for (int j = 0; j < 100000000; j++) {
                Math.sqrt(j);
            }
            long end = System.currentTimeMillis();
            System.out.println("CPU-intensive task iteration " + (i + 1) + " took " + (end - start) + " ms");
        }

        try {
            System.out.println("Simulating long startup time...");
            Thread.sleep(10000); // 10 seconds
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Application started successfully!");
    }
}
