package task2;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Restaurant {

    Lock lock = new ReentrantLock();
    Condition condition = lock.newCondition();
    boolean buffer = false;

    public void producer(String meal) throws InterruptedException {
        lock.lock();
        try {
            while (buffer) {
                condition.await();
            }
            Thread.sleep(1000);
            System.out.println("Ovqat tayyorlandi: " + meal);
            buffer = true;

            condition.signal();
        } finally {
            lock.unlock();
        }
    }

    public void consume() throws InterruptedException {
        lock.lock();
        try {
            while (!buffer) {
                condition.await();
            }

            System.out.println("Ovqat Consumerda");
            buffer = false;

            condition.signal();
        } finally {
            lock.unlock();
        }
    }
}