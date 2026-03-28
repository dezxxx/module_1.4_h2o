package com.dezxxx.h2o;

import java.util.ArrayList;
import java.util.List;

public class H2OApp {
    public static void main(String[] args) throws InterruptedException {
        H2O h2o = new H2O();

        int n = 10; // сколько молекул хотим

        List<Thread> threads = new ArrayList<>();

        for (int i = 0; i < n; i++) {

            Thread h1 = new Thread(() -> {
                try {
                h2o.hydrogen(() -> {});
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

         });

            Thread h2 = new Thread(() -> {
                try {
                    h2o.hydrogen(() -> {});
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            });

            Thread o = new Thread(() -> {
                try {
                    h2o.oxygen(()->{

                    });
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

            });

            threads.add(h1);
            threads.add(h2);
            threads.add(o);
        }

        // запускаем все
        for (Thread t : threads) {
            t.start();
        }

        // ждём завершения
        for (Thread t : threads) {
            t.join();
        }
    }
}