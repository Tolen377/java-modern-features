package Dates;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.TimeZone;

public class Examples {

    //Usar siempre LocalDateTime, LocalDate y dejar de utilzar
    //Calendar y Date
    public static void main(String[] args) {
        LocalDateTime now = LocalDateTime.now();
        //System.out.println(now);

        Instant stored = sendFromMexico(now);
        //System.out.println(stored);

        consultFromSpain(stored);
    }

    public static Instant sendFromMexico(LocalDateTime localDateTime) {
        ZoneId mexico = ZoneId.of("America/Mexico_City");

        ZonedDateTime mexicoTime = localDateTime.atZone(mexico);

        System.out.println("📤 Enviado desde México:");
        System.out.println(mexicoTime);

        // Simulamos guardar en BD (UTC)
        return mexicoTime.toInstant();
    }

    public static void consultFromSpain(Instant storedInstant) {
        ZoneId spain = ZoneId.of("Europe/Madrid");

        ZonedDateTime spainTime = storedInstant.atZone(spain);

        System.out.println("\n📥 Consultado desde España:");
        System.out.println(spainTime);
    }

}
