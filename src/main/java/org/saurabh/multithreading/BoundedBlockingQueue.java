package org.saurabh.multithreading;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

class BoundedBlockingQueue<T> {

    private final int queueCapacity;
    private volatile int currentSize = 0;
    private Object[] queue;
    private int head;
    private int tail;
    private final ReentrantLock lock = new ReentrantLock(true);
    private final Condition enqueueCondition = lock.newCondition();
    private final Condition dequeueCondition = lock.newCondition();

    public BoundedBlockingQueue(int capacity) {
        if(capacity <=0) {
            throw new IllegalArgumentException("Capacity has to be positive.");
        }
        this.queueCapacity = capacity;
        queue = new Object[queueCapacity];
    }

    public void enqueue(T element) throws InterruptedException {
        lock.lockInterruptibly();
        try{
            while(currentSize == queueCapacity){
                enqueueCondition.await();
            }
            queue[head] = element;
            head = (head == queueCapacity-1)?0:head+1;
            currentSize++;
            dequeueCondition.signal();
        }finally {
            lock.unlock();
        }
    }

    public T dequeue() throws InterruptedException {
        T element;
        lock.lockInterruptibly();
        try{
            while(currentSize == 0){
                dequeueCondition.await();
            }
            element = (T)queue[tail];
            tail = (tail == queueCapacity-1)?0:tail+1;
            currentSize--;
            enqueueCondition.signal();
       }finally {
            lock.unlock();
        }
        return element;
    }

    public int size() {
        return this.currentSize;
    }
}
