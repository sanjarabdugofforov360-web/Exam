package task2;

import java.util.Objects;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Restourant {
    Lock lock = new ReentrantLock();
    Condition condition = lock.newCondition();

    String dish;

    public void producer(String meal) {
        lock.lock();
        try {
            while (dish != null) {
                condition.await();
            }
            Thread.sleep(500);
            dish = meal;
            System.out.println("Order is ready " + dish);
            condition.signalAll();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            lock.unlock();
        }
    }

    public void consumer() {
        lock.lock();
        try {
            while (dish == null) {
                condition.await();
            }
            String res = dish;
            dish = null;
            System.out.println("Take meal is " + res);
            condition.signalAll();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            lock.unlock();
        }

    }
}
