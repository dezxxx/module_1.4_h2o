package com.dezxxx.h2o;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.*;

public class ExecutorApp {
    public static void main(String[] args) throws InterruptedException {


        H2O h2o = new H2O();
        int n = 100;


          ExecutorService executor = Executors.newFixedThreadPool(3);
          for (int i = 0; i < n; i++) {
              executor.submit(() -> {
                  try{
                      h2o.hydrogen(()->{});
                      Thread.sleep(1000);
                  }catch(Exception e){
                      Thread.currentThread().interrupt();
                  }
              });

              executor.submit(() -> {
                  try{
                      h2o.hydrogen(()->{});
                      Thread.sleep(1000);
                  }catch(Exception e){
                      Thread.currentThread().interrupt();
                  }
              });

              executor.submit(() -> {
                  try{
                      h2o.oxygen(()->{});
                      Thread.sleep(1000);
                  }catch(Exception e){
                      Thread.currentThread().interrupt();
                  }
              });
          }
          executor.shutdown();
          executor.awaitTermination(1, TimeUnit.MINUTES);

        }

}
