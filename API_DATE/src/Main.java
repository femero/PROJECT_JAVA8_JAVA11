import java.time.*;
import java.time.format.DateTimeFormatter;

public class Main {
    public static void main (String[] args) {
  /*      LocalDate hoy = LocalDate.now ();
        System.out.println ("Hoy es: " + hoy);
        LocalDate nacimiento = LocalDate.of (1990, 5, 4);
        System.out.println ("Fecha de nacimiento: " + nacimiento);*/

        /*LocalTime horaActual = LocalTime.now ();
        System.out.println ("Hora actual: " + horaActual.format (DateTimeFormatter.ofPattern ("HH:mm:ss")));
        LocalTime almuerzo = LocalTime.of (13, 30);
        System.out.println ("Hora de almuerzo: " + horaActual);*/

  /*      LocalDateTime ahora = LocalDateTime.now ();
        System.out.println ("Fecha y hora actual: " + ahora.format (DateTimeFormatter.ofPattern ("dd/MM/yy HH:mm:ss")));
        LocalDateTime cita = LocalDateTime.of (2025, 5, 4, 15, 0);
        System.out.println ("Fecha y hora de la cita: " + cita);*/

/*        ZonedDateTime berlin = ZonedDateTime.now (ZoneId.of ("Europe/Berlin"));
        System.out.println ("Fecha y hora en Berlin: " + berlin);

        ZonedDateTime tokyo = ZonedDateTime.now (ZoneId.of ("Asia/Tokyo"));
        System.out.println ("Fecha y hora en Tokyo: " + tokyo);*/

/*        Instant instantAhora = Instant.now ();
        System.out.println ("Instante actual: " + instantAhora);*/

/*        Period edad = Period.between (nacimiento, hoy);
        System.out.println ("Edad: " + edad.getYears () + " años, " + edad.getMonths () + " meses, " + edad.getDays () + " días");*/

        LocalTime inicio = LocalTime.of (12, 0);
        LocalTime fin = LocalTime.of (14, 30);
        Duration duracion = Duration.between (inicio, fin);
        System.out.println ("Duración: " + duracion.toHours () + " horas,  " + duracion.toMinutes () % 60 + " minutos");

    }
}
