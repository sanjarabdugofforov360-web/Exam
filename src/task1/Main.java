package task1;

import java.math.BigDecimal;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Main {
    public static void main(String[] args) {

/*
        AtomicInteger atomicInteger = new AtomicInteger();


        Executor executor= Executors.newFixedThreadPool(5);

        for(int i=0;i<=10000;i++){
            Runnable runnable=()->{
                try {
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                atomicInteger.incrementAndGet();
                System.out.println(atomicInteger.get());

            };
            executor.execute(runnable);

        }*/
        Lock lock = new ReentrantLock();
        Runnable runnable = () -> {
            lock.lock();
            try {
                for (int i = 0; i <= 20; i++) {
                    System.out.println(Thread.currentThread().getName() + " -> " + i);
                }
            } finally {
                lock.unlock();
            }
        };
        Thread thread1 = new Thread(runnable);
        Thread thread2 = new Thread(runnable);
        thread1.start();
        thread2.start();






    }
}
