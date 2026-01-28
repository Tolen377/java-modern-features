package poo.records;

interface Figure {
    public double calculateArea();
}

record Square(double side) implements Figure {

    @Override
    public double calculateArea() {
        return Math.pow(this.side, 2);
    }
}

record Circule(double radio) implements Figure {

    @Override
    public double calculateArea() {
        return Math.PI * this.radio * this.radio;
    }
}

public class RecordsInterfaces {
    public static void main(String[] args) {
        var square = new Square(10);
        var circle = new Circule(12);

        System.out.println("Area del cuadrado: " + square.calculateArea());
        System.out.println("Area del circulo: " + circle.calculateArea());
    }

}
