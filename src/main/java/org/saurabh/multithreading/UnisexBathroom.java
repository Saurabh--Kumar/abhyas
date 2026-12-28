package org.saurabh.multithreading;


import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

class Person{
    public int gender; // 0 - male, 1 - female
    public void doBusiness(){}

    public boolean isMale(){
        return this.gender == 0;
    }
}

public class UnisexBathroom {

    private final int batchSize;
    private int currentlyUsedByGender = 0;
    private final ReentrantLock lock = new ReentrantLock();
    private int currentPeopleInBathroom = 0;
    private int peopleInCurrentBatch = 0;
    private int[] genderWaiting = new int[]{0,0};
    private Condition[] genderWaitingCondition = new Condition[]{lock.newCondition(), lock.newCondition()};

    public UnisexBathroom(int batchSize) {
        if(batchSize <= 0) {
            throw new IllegalArgumentException("Batch size has to be positive");
        }
        this.batchSize = batchSize;
    }


    public void useBathroom(Person p) throws InterruptedException {
        int otherGender = p.gender == 1 ? 0: 1;

        lock.lock();
        try{
            if(p.gender != currentlyUsedByGender && currentPeopleInBathroom == 0 && genderWaiting[otherGender]== 0){
                currentlyUsedByGender = p.gender;
                peopleInCurrentBatch = 0;
            }

            while (peopleInCurrentBatch==batchSize || currentlyUsedByGender != p.gender){
                genderWaiting[p.gender]++;
                genderWaitingCondition[p.gender].await();
                genderWaiting[p.gender]--;
            }
            currentPeopleInBathroom++;
            peopleInCurrentBatch++;

        } catch (InterruptedException e) {
            genderWaiting[p.gender] --;
            if(currentPeopleInBathroom == 0 && genderWaiting[otherGender] > 0 && genderWaiting[p.gender] == 0) {
                currentlyUsedByGender = otherGender;
                peopleInCurrentBatch=0;
                genderWaitingCondition[otherGender].signalAll();
            }
            throw new InterruptedException();
        } finally {
            lock.unlock();
        }

        try {
            p.doBusiness();
        } finally {
            lock.lock();
            try {
                currentPeopleInBathroom--;
                if (currentPeopleInBathroom == 0) {
                    peopleInCurrentBatch=0;
                    if (genderWaiting[otherGender] > 0) {
                        currentlyUsedByGender = otherGender;
                        genderWaitingCondition[otherGender].signalAll();
                    } else {
                        genderWaitingCondition[p.gender].signalAll();
                    }
                } else {
                    if (genderWaiting[otherGender] == 0) {
                        peopleInCurrentBatch--;
                        genderWaitingCondition[p.gender].signalAll();
                    }
                }
            } finally {
                lock.unlock();
            }
        }

    }
}
