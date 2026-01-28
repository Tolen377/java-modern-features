package collections;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class Examples {
    /*métodos de fábrica estáticos para crear colecciones inmutables*/

    public static void main(String[] args) {
        var rockBands = List.of("Radiohead", "Pink Floyd", "Led Zepellin");
        System.out.println(rockBands.getClass());

        var videogames = Set.of("God of War", "Darksiders", "Call of Duty");
        System.out.println(videogames.getClass());

        var books = Map.of(1, "Ficciones", 2, "La mueste de Artemio Cruz");
        System.out.println(books.getClass());

        //otros metodos
        /*CopyOf*/
    }
}
