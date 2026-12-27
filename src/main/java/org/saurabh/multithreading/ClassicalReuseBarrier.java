package org.saurabh.multithreading;

import java.util.concurrent.BrokenBarrierException;

public class ClassicalReuseBarrier {
    private static class Generation {
        Generation () {
        }
        boolean broken = false;
    }

    private final int maxThreads;
    private int count = 0;
    private final Object lock = new Object();
    private Generation generation = new Generation();

    public ClassicalReuseBarrier(int n) {
        if(n <= 0){
            throw new IllegalArgumentException();
        }
        maxThreads = n;
    }

    public void await() throws InterruptedException, BrokenBarrierException {
        synchronized (lock) {
            final Generation threadGeneration = this.generation;
            if(threadGeneration.broken){
                throw new BrokenBarrierException();
            }

            if(Thread.currentThread().isInterrupted()){
                threadGeneration.broken = true;
                count = 0;
                lock.notifyAll();
                throw new InterruptedException();
            }
            count++;

            if(count == maxThreads){
                startNewGeneration();
                lock.notifyAll();
            } else {
                while (! threadGeneration.broken && threadGeneration == generation ){
                    try {
                        lock.wait();
                    } catch (InterruptedException e) {
                        if(threadGeneration == generation && !threadGeneration.broken) {
                            threadGeneration.broken = true;
                            count = 0;
                            lock.notifyAll();
                            throw e;
                        } else {
                            Thread.currentThread().interrupt();
                        }
                    }
                }
            }

            if(threadGeneration.broken){
                throw new BrokenBarrierException();
            }
        }

    }

    private void startNewGeneration() {
        this.generation = new Generation();
        count = 0;
    }
}
