package collections;

import java.util.List;

public class StreamsWithCollections {
    public static void main(String[] args) {
        var employees = List.of("Arturo", "Angel", "Luis", "Rodrigo");

        var filter = employees.stream().filter(e -> e.startsWith("A")).toList();

        System.out.println(filter);
    }
}
