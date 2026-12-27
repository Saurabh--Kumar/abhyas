package org.saurabh.multithreading;

import java.util.concurrent.BrokenBarrierException;

public class Barrier {
    private int count;
    private final int maxThreads;
    private Object lock = new Object();
    private boolean broken = false;

    public Barrier(int n){
        if(n <= 0){
            throw new IllegalArgumentException("N should be positive");
        }
        count = 0;
        maxThreads = n;
    }

    public void await() throws BrokenBarrierException {
        synchronized (lock) {
            if(broken){
                throw new BrokenBarrierException();
            }
            count++;

            if (count == maxThreads) {
                notifyAll();

            } else {
                while (! broken && count < maxThreads) {
                    try {
                        wait();
                    } catch (InterruptedException e) {
                        broken = true;
                        notifyAll();
                        throw new BrokenBarrierException(e.getMessage());
                    }
                }
            }
            if(broken){
                throw new BrokenBarrierException();
            }
        }

    }
}
