package apis;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;


class TolenFileReader implements AutoCloseable {
     private String file;

    public TolenFileReader(String file) {
        this.file = file;
    }

    public void read() {
         System.out.printf("leyendo el archivo %s \n", file);
     }

    @Override
    public void close() throws Exception {
        System.out.printf("Cerrando el archivo: %s", file);
    }
}


public class TryWithResources {
    //El recurso a cerrar debe implementar Closable / AutoCloseable

    public static void main(String[] args) {
        //defaultReader();
        customReader();
    }

    public static void customReader() {
        try(TolenFileReader tr = new TolenFileReader("archivo.txt")) {
            tr.read();
        }catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }


    public static void defaultReader() {
        try(BufferedReader br = new BufferedReader(new FileReader
                ("C:\\Users\\Artur\\Desktop\\entrevista.txt"))) {

            br.lines().forEach(System.out::println);

        }catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
