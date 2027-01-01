package org.saurabh.multithreading;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class BoundedBlockingQueueSeparateLocks<T> {

    private final int capacity;
    private final ReentrantLock enqueueLock = new ReentrantLock();
    private final ReentrantLock dequeueLock = new ReentrantLock();
    private final Condition enqueueLockCondition = enqueueLock.newCondition();
    private final Condition dequeueLockCondition = dequeueLock.newCondition();
    private final AtomicInteger currentElementsCount = new AtomicInteger(0);
    private final Object[] queue;
    private int enQueueIndex = 0;
    private int dequeueIndex = 0;

    public BoundedBlockingQueueSeparateLocks(int capacity) {
        if(capacity <=0 ){
            throw new IllegalArgumentException("Capacity has to be > 0");
        }
        this.capacity = capacity;
        queue = new Object[capacity];
    }

    public void enqueue(T element) throws InterruptedException {
        enqueueLock.lockInterruptibly();
        int totalElements;
        try{
            while(capacity == currentElementsCount.get()){
                enqueueLockCondition.await();
            }
            queue[enQueueIndex] = element;
            if(enQueueIndex+1 == capacity){
                enQueueIndex = 0;
            } else {
                enQueueIndex++;
            }
            totalElements = currentElementsCount.addAndGet(1);
            if(totalElements<capacity){
                enqueueLockCondition.signal();
            }
        } finally {
            enqueueLock.unlock();
        }

        if(totalElements == 1){
            dequeueLock.lock();
            try {
                dequeueLockCondition.signal();
            } finally {
                dequeueLock.unlock();
            }
        }
    }

    public T dequeue() throws InterruptedException {
        dequeueLock.lockInterruptibly();
        int totalElements;
        T element;
        try{
            while(currentElementsCount.get() == 0){
                dequeueLockCondition.await();
            }
            element = (T)queue[dequeueIndex];
            queue[dequeueIndex] = null;
            if(dequeueIndex+1 == capacity){
                dequeueIndex = 0;
            } else {
                dequeueIndex++;
            }
            totalElements = currentElementsCount.decrementAndGet();
            if(totalElements > 0){
                dequeueLockCondition.signal();
            }
        } finally {
            dequeueLock.unlock();
        }

        if(totalElements == capacity-1){
            enqueueLock.lock();
            try {
                enqueueLockCondition.signal();
            } finally {
                enqueueLock.unlock();
            }
        }

        return element;
    }
}
