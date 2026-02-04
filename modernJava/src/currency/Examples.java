package currency;

/* Crear un hilo heredando la clase thread
*  Con Runnable(lambda) y clase Thread
*  Clase implementando Runnable
*  Thread pool
* */


import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Examples {

    public static void main(String[] args) {
        System.out.println("Inicializando lecturas");
        //createFileDataTest();
        Path path = Paths.get("D:\\java\\Java moderno\\test\\");

        try (ExecutorService executor = Executors.newFixedThreadPool(4);
             Stream<Path> stream = Files.list(path)) {

            stream.filter(Files::isRegularFile).forEach(p -> {
                executor.submit(() -> process(p));
            });

            executor.shutdown();
            var wait = executor.awaitTermination(1, TimeUnit.MINUTES);
            if (wait) {
                System.out.println("dsfd");
            }

        } catch (IOException | InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println(e.getMessage());
        }


        System.out.println("Finalizando lecturas");
    }

    public static void process(Path filePath) {
        try(BufferedReader br = Files.newBufferedReader(filePath)) {
            var content = br.readLine();
            var threadName = Thread.currentThread().getName();

            System.out.println(content + " leido por " + threadName);
            Thread.sleep(2000);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static void createFileDataTest() {
        // D:\java\Java moderno\test\
        var basePath = "D:\\java\\Java moderno\\test\\";
        var content = "Contenido numero %d";

        IntStream.range(1, 10).forEach(i -> {
            var filePath = Path.of(basePath, "file_%d.txt".formatted(i));

            try(BufferedWriter writer = Files.newBufferedWriter(filePath)) {
                writer.write(content.formatted(i));
                System.out.println("Archivo creado con éxito: " + filePath.toAbsolutePath());
            } catch (IOException e) {
                System.err.println("Error al crear el archivo: " + e.getMessage());
            }
        });
    }
}
