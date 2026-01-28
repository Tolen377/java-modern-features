package strings;

public class UseNewStrMethods {

    /*String.formatted*/
    public static void main(String[] args) {
        var message = strFormatted("Hola %s, bienvenido a %s", "Arturo T", "Beith Kafe");
        repeat(message);
        System.out.println(message.isBlank());

        readLines();
    }

    public static String strFormatted(String template, String client, String place) {
        return template.formatted(client, place);
    }

    public static void  repeat(String str) {
        System.out.println(str.repeat(3));
    }

    public static void readLines() {
        var conversation = """
            Hola como estas??
            bien y tu que tal
            XDD
            """;

        conversation.lines().forEach(System.out::println);
    }
}