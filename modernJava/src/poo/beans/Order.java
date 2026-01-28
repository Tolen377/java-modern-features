package poo.beans;

public class Order {
    private OrderStatus status;
    private int price;

    public Order(OrderStatus status, int price) {
        this.status = status;
        this.price = price;
    }

    // Accesores
    public OrderStatus status() {
        return status;
    }

    public int price() {
        return price;
    }

    /*Una clase debe tener comportamiento cuando ese comportamiento pertenece al dominio
     que representa.*/

    /*Evitar setters*/

    public void cancelar() {
        if (status == OrderStatus.CANCELADA) {
            throw new IllegalStateException("La orden ya está cancelada");
        }
        status = OrderStatus.CANCELADA;
    }

    public void generarCuenta() {
        if (status != OrderStatus.CREADA) {
            throw new IllegalStateException("No se puede facturar");
        }
        price = 290;
        status = OrderStatus.FACTURADA;
    }
}