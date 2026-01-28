package Instanceof;

public class Examples {

    public static void main(String[] args) {
        castOldMessage("Luis es gay");
        castNewMessage("Luis es ganso");
        validMessage("Estas hablando conmigo?");
    }

    public static void validMessage(Object message) {
        if (message instanceof String s && s.length() > 10) {
            throw new IllegalArgumentException("Mensaje demasiado largo");
        }
    }

    // Manera moderna de instaceof en java
    public static void castNewMessage(Object message) {
        if (message instanceof String s) {
            System.out.println(s);
        }
    }

    // Manera tradicional de instaceof en java
    public static void castOldMessage(Object message) {
        if (message instanceof String) {
            String strMessage = (String) message;
            System.out.println(strMessage);
        }
    }
}
