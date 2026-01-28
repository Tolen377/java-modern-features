package modernSwitch;

interface Figure {}

class Square implements Figure {
    private double side;

    public Square(double side) {
        this.side = side;
    }

    public double getSide() {
        return side;
    }
}

class Circle implements Figure {
    private double radio;

    public Circle(double radio) {
        this.radio = radio;
    }

    public double getRadio() {
        return radio;
    }

}

public class PatternMatching {

    public static void main(String[] args) {
        Square s = new Square(60.3); //3,636.08
        Circle c = new Circle(23); //1,661.90

        System.out.println(getArea(s));
        System.out.println(getArea(c));
    }

    public static double getArea(Figure figure) {
        return switch (figure) {
            case Square s -> Math.pow(s.getSide(), 2);
            case Circle c -> Math.PI * Math.pow(c.getRadio(),2);
            default -> throw new IllegalStateException("Invalid figure: " + figure);
        };
    }
}
