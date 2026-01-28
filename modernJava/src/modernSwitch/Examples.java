package modernSwitch;

public class Examples {

    public static void main(String[] args) {
        //System.out.println(oldSwitch(3));
        //System.out.println(modernSwitch(2));
        System.out.println(getErrorType(500));
    }

    public static String getErrorType(int errorCode) {
        return switch (errorCode) {
            case 200, 201, 204 -> "Successful";
            case 400, 401, 403 -> "Client Error";
            case 500, 502, 503 -> "Server Error";
            default -> "Error";
        };
    }

    public static String modernSwitch(int number) {
        return switch (number) {
            case 1 -> "Uno";
            case 2 -> "Dos";
            default -> "Otro";
        };
    }

    public static String oldSwitch(int number) {
        String numberName = "";

        switch (number) {
            case 1:
                numberName = "Uno";
                break;
            case 2:
                numberName = "Dos";
                break;
            default:
                numberName = "Otro";
                break;
        }
        return numberName;
    }

}