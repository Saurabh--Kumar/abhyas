package org.saurabh.multithreading;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class BarrierNonClassical {
    private int count;
    private final int maxThreads;
    private final ReentrantLock lock = new ReentrantLock();
    private final Condition condition= lock.newCondition();
    private boolean broken = false;

    public BarrierNonClassical(int n){
        if(n <= 0){
            throw new IllegalArgumentException("N should be positive");
        }
        count = 0;
        maxThreads = n;
    }

    public void await() throws BrokenBarrierException, InterruptedException {
        lock.lock();
        try {
            if(broken){
                throw new BrokenBarrierException();
            }
            count++;

            if (count == maxThreads) {
                condition.signalAll();

            } else {
                while (! broken && count < maxThreads) {
                    try {
                        condition.await();
                    } catch (InterruptedException e) {
                        if(count < maxThreads) {
                            broken = true;
                            condition.signalAll();
                        }
                        throw e;
                    }
                }
            }
            if(broken){
                throw new BrokenBarrierException();
            }
        } finally {
            lock.unlock();
        }

    }
}
