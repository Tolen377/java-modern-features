package poo.records;

// Constructores sobrecargados
record Dish(int id, String name, String category, double price) {
    // Los recors solo permiten campos estaticos
    private static final double IVA = 1.16;

    Dish{ }

    Dish(int id, String name) {
        this(id, name, "Default", 0);
    }

    Dish(int id, String name, double price) {
        this(id, name, "Default", price);
    }

    // Metodos en records, tambien pueden ser estaticos
    public double finalPrice() {
        return price * IVA;
    }

}

public class ConstructorExamples {
    public static void main(String[] args) {
        var dish = new Dish(1, "Sandwitch de pollo", 85);
        System.out.println(dish);
        System.out.println("Precio final: " + dish.finalPrice());
    }
}
