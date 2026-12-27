package org.saurabh.multithreading;

import java.util.concurrent.locks.ReentrantLock;

class TrafficLight_1279 {

    private final ReentrantLock lock = new ReentrantLock();
    private int currentUnblockedRoad = 1;


    public TrafficLight_1279() {

    }

    public void carArrived(
            int carId,           // Unique ID of the car
            int roadId,          // 1 (Road A) or 2 (Road B)
            int direction,       // 1-2 for Road A, 3-4 for Road B
            Runnable turnGreen,  // Turns the traffic light green on this car's road
            Runnable crossCar    // Lets this car cross the intersection
    ) {
        lock.lock();
        try{
            if(roadId != currentUnblockedRoad) {
                currentUnblockedRoad = roadId;
                turnGreen.run();
            }
            crossCar.run();
        } finally {
            lock.unlock();
        }
    }
}
