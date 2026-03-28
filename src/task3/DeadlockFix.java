package task3;

public class DeadlockFix {
    private final Object lock1 = new Object();
    private final Object lock2 = new Object();

    Thread t1 = new Thread(() -> {
        synchronized (lock1) {
            synchronized (lock2) {
                System.out.println("Thread 1 worked");
            }
        }
    });

    Thread t2 = new Thread(() -> {
        synchronized (lock1) {
            synchronized (lock2) {
                System.out.println("Thread 2 worked");
            }
        }
    });
}
