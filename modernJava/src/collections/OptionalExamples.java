package collections;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Optional;

public class OptionalExamples {

    public static Optional<Path> getFile(String srtPath) {

        Path path = Paths.get(srtPath);

        return Files.exists(path) ? Optional.of(path) : Optional.empty();
    }

    public static void main(String[] args) {

        //Ya no utilizar isPresent, recomendado ifPresent
        // De igual manera se aconseja ya no usar get
        var path = getFile("C:\\Users\\Artur\\Desktop\\entrevista.txt").orElseThrow(
                () ->new IllegalArgumentException("El archivo no existe"));

        try(BufferedReader br = Files.newBufferedReader(path)) {

            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

}
