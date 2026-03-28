package task1;

public class Main2 {
    public static void main(String[] args) throws InterruptedException {
        //========== Bu yerda race condition bor ===========
        ProblemRaceCondition raceCondition = new ProblemRaceCondition();
        Thread thread = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                raceCondition.counter();
            }
        });

        Thread thread2 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                raceCondition.counter();
            }
        });

        Thread thread1 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                raceCondition.counter();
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
