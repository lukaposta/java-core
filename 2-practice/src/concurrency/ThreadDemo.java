package concurrency;

public class ThreadDemo {
    public static void main(String[] args) throws InterruptedException {

        Thread worker1 = new Thread(() -> {
            System.out.println("Worker 1 počeo");
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
            System.out.println("Worker 1 završio");
        });

        Thread worker2 = new Thread(() -> {
            System.out.println("Worker 2 počeo");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
            System.out.println("Worker 2 završio");
        });

        worker1.start();
        worker2.start();

        worker1.join();
        worker2.join();

        System.out.println("Svi poslovi završeni!");
    }
}
