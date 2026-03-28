package task1;

public class Main {
    public static void main(String[] args) throws InterruptedException {

        // ========== Race condition bartaraf etildi ==========
        RaceCondition raceCondition = new RaceCondition();

       Thread thread=new Thread(() -> {
           for (int i=0; i<10000; i++) {
               raceCondition.increment();
           }
       });

        Thread thread2=new Thread(() -> {
            for (int i=0; i<10000; i++) {
                raceCondition.increment();
            }
        });

        Thread thread1=new Thread(() -> {
            for (int i=0; i<10000; i++) {
                raceCondition.increment();
            }
        });

        thread.start();
        thread2.start();
        thread1.start();

        thread1.join();
        thread2.join();
        thread.join();

        System.out.println(raceCondition.count);
    }
}
