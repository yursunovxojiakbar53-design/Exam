package task3;

public class Deadlock {

    private final Object lock1 = new Object();
    private final Object lock2 = new Object();

    public void method1() {
        synchronized (lock1) {
            System.out.println("Thread-1 take lock1");

            try { Thread.sleep(100);
            }catch (Exception e) {

            }

            synchronized (lock2) {
                System.out.println("Thread-1 take lock2");
            }
        }
    }

    public void method2() {
        synchronized (lock2) {
            System.out.println("Thread-2 take lock2");

            try { Thread.sleep(100);
            }catch (Exception e) {

            }

            synchronized (lock1) {
                System.out.println("Thread-2 take lock1");
            }
        }
    }
}

