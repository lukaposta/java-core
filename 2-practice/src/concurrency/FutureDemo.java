package concurrency;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class FutureDemo {
    public static void main(String[] args) throws InterruptedException, ExecutionException {
        try (ExecutorService executor = Executors.newFixedThreadPool(2)) {
            Future<Integer> future1 = executor.submit(() -> {
                Thread.sleep(2000);
                return 100 + 200;
            });

            Future<Integer> future2 = executor.submit(() -> {
                Thread.sleep(1000);
                return 50 * 4;
            });

            System.out.println("Rezultat 1: " + future1.get());
            System.out.println("Rezultat 2: " + future2.get());
        }
    }
}
