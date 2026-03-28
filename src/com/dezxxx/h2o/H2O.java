package com.dezxxx.h2o;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.Semaphore;

public class H2O {
    private final Semaphore hydrogenSemaphore = new Semaphore(2);
    private final Semaphore oxygenSemaphore = new Semaphore(1);

    private final CyclicBarrier startBarrier = new CyclicBarrier(3);
    private final CyclicBarrier endBarrier = new CyclicBarrier(3);

    private final Object printLock = new Object();
    private final StringBuilder molecule = new StringBuilder();

    public H2O() {
    }

    public void hydrogen(Runnable releaseHydrogen) throws InterruptedException {
        hydrogenSemaphore.acquire();
        try {
            awaitBarrier(startBarrier);

            releaseHydrogen.run();
            addSymbol("H");

            awaitBarrier(endBarrier);
        } finally {
            hydrogenSemaphore.release();
        }
    }

    public void oxygen(Runnable releaseOxygen) throws InterruptedException {
        oxygenSemaphore.acquire();
        try {
            awaitBarrier(startBarrier);

            releaseOxygen.run();
            addSymbol("O");

            awaitBarrier(endBarrier);
        } finally {
            oxygenSemaphore.release();
        }
    }

    private void addSymbol(String symbol) {
        synchronized (printLock) {
            molecule.append(symbol);

            if (molecule.length() == 3) {
                System.out.println(molecule);
                molecule.setLength(0);
            }
        }
    }

    private void awaitBarrier(CyclicBarrier barrier) throws InterruptedException {
        try {
            barrier.await();
        } catch (BrokenBarrierException e) {
            throw new RuntimeException(e);
        }
    }
}