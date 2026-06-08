package task3;



public class Deadlock {

    private  static  Object lock1 = new Object();
    private  static  Object lock2 = new Object();

    public static void main(String[] args) {


        Thread thread = new Thread(() -> {
            synchronized (lock1) {
                System.out.println("thread lock1ni oldi");
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
            });
            Thread thread1 = new Thread(() -> {
                synchronized (lock2) {
                    System.out.println("thread 2: Lock 2 ni ushladi");
                    try {
                        Thread.sleep(50);
                    } catch (InterruptedException e) {
                    }

                    System.out.println("thread 2: Lock 1 ni kutyapti...");
                    synchronized (lock1) {
                        System.out.println("thread 2: Ikkala lockni ham oldi");
                    }
                }
            });



        Thread thread2 = new Thread(() -> {
            synchronized (lock2) {
                System.out.println("thread2 lock2ni oldi");
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        thread.start();
        thread1.start();
        thread2.start();


    }
    }