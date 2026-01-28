package modernSwitch;

public class PatternMatchingWhen {

    public static void main(String[] args) {
        System.out.println(getErrorType(6001));
    }

    // Solo tiene soporte para objetos, aun no primitivos
    public static String getErrorType(Integer httpStatus) {
        return switch (httpStatus) {
            case Integer status when status >= 100 && status < 200 -> "Informational";
            case Integer status when status >= 200 && status < 300 -> "Success";
            case Integer status when status >= 300 && status < 400 -> "Redirection";
            case Integer status when status >= 400 && status < 500 -> "Client Error";
            case Integer status when status >= 500 && status < 600 -> "Server Error";
            default -> "Unknown";
        };
    }
}