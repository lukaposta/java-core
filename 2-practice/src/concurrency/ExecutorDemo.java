package concurrency;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorDemo {
    public static void main(String[] args) throws InterruptedException, ExecutionException {

        try (ExecutorService executor = Executors.newFixedThreadPool(2)) {

            executor.submit(() -> {
                System.out.println("Zadatak 1 počeo");
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
                System.out.println("Zadatak 1 završio");
            });

            executor.submit(() -> {
                System.out.println("Zadatak 2 počeo");
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
                System.out.println("Zadatak 2 završio");
            });

        }

        System.out.println("Svi zadaci završeni!");
    }
}
