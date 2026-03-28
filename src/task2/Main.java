package task2;


public class Main {
    public static void main(String[] args) {

        Restaurant restaurant = new Restaurant();

        String[] meals={"Osh","Pizza","Lagmon"};

        // Producer thread
        Thread producer = new Thread(() -> {
            try {
                    for (int i=0;i<meals.length;i++) {
                        restaurant.producer(meals[i]);
                    }
                    Thread.sleep(3000); //

            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        Thread consumer = new Thread(() -> {
            try {
                while (true) {
                    restaurant.consume();
                    Thread.sleep(3000);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        producer.start();
        consumer.start();
    }
}