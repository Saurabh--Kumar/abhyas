package org.saurabh.multithreading;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

class TrafficLightConcurrent {

    private final ReentrantLock lock = new ReentrantLock();
    private int currentUnblockedRoad = 1;
    private final int maxBatch;
    private int[] roadWaiting = new int[]{0,0};
    private Condition[] roadBlockedCondition = new Condition[]{lock.newCondition(), lock.newCondition()};
    private int currentCarsInBatch = 0;
    private int carsInTurn = 0;

    public TrafficLightConcurrent(int maxBatch) {
        if(maxBatch <=0){
            throw new IllegalArgumentException("Batch size must be positive");
        }
        this.maxBatch = maxBatch;
    }

    public void carArrived(
            int carId,           // Unique ID of the car
            int roadId,          // 1 (Road A) or 2 (Road B)
            int direction,       // 1-2 for Road A, 3-4 for Road B
            Runnable turnGreen,  // Turns the traffic light green on this car's road
            Runnable crossCar    // Lets this car cross the intersection
    ) throws InterruptedException {
        int otherRoad = (roadId == 1) ? 2 : 1;
        lock.lock();
        try {
            if (carsInTurn == 0 && roadWaiting[otherRoad - 1] == 0) {
                currentUnblockedRoad = roadId;
            }
            while ((roadId == currentUnblockedRoad && carsInTurn == maxBatch) || roadId != currentUnblockedRoad) {
                roadWaiting[roadId - 1]++;
                roadBlockedCondition[roadId - 1].await();
                roadWaiting[roadId - 1]--;
            }
            if (carsInTurn < maxBatch) {
                currentCarsInBatch++;
                carsInTurn++;
            }
        } catch (InterruptedException e) {
            roadWaiting[roadId - 1]--;
            if(currentUnblockedRoad == roadId && roadWaiting[otherRoad -1] > 0 && roadWaiting[roadId -1] == 0 && currentCarsInBatch == 0){
                currentUnblockedRoad = roadId;
                carsInTurn = 0;
                roadBlockedCondition[otherRoad -1].signalAll();
            }
            throw new InterruptedException();
        } finally {
            lock.unlock();
        }

        try {
            crossCar.run();
        } finally {

            lock.lock();
            try {
                currentCarsInBatch--;
                if (currentCarsInBatch == 0) {
                    carsInTurn = 0;
                    if (roadWaiting[otherRoad - 1] == 0) {
                        roadBlockedCondition[roadId - 1].signalAll();
                    } else {
                        currentUnblockedRoad = otherRoad;
                        roadBlockedCondition[otherRoad - 1].signalAll();
                    }
                }
            } finally {
                lock.unlock();
            }
        }
    }
}
