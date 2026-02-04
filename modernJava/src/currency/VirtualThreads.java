package currency;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.IntStream;

public class VirtualThreads {

    // los hilos virtuales viven dentro de la JVM
    public static void main(String[] args) {
        Runnable r = () -> {
            try {
                System.out.printf("Worker: %s%n", Thread.currentThread());
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        };

        try(ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {

            IntStream.range(1,11).forEach( i -> executor.submit(r) );

            executor.shutdown();

        }

    }
}
