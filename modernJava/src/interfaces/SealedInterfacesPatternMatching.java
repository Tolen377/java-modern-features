package interfaces;

sealed interface PaymentStatus permits Pending, Paid, Failed{}

record Pending() implements PaymentStatus {}
record Paid() implements PaymentStatus {}
record Failed(String error) implements PaymentStatus {}

public class SealedInterfacesPatternMatching {

    public static String message(PaymentStatus status) {
        return switch (status) {
            case Pending pending -> "En proceso";
            case Paid paid-> "Pago exitoso";
            case Failed f -> "Error: " + f.error();
        };
    }

    public static void main(String[] args) {
        var status = new Failed("El banco rechazo la transaccion");
        System.out.println(message(status));
    }
}
