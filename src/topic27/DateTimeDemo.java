import java.time.*;
import java.time.format.DateTimeFormatter;

public class DateTimeDemo {
    public static void main(String[] args) {
        LocalDate today = LocalDate.now();
        LocalDateTime now = LocalDateTime.now();
        ZonedDateTime z = ZonedDateTime.now(ZoneId.systemDefault());
        System.out.println("today=" + today);
        System.out.println("now=" + now.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
        System.out.println("zoned=" + z);
        // math
        System.out.println("plus7=" + today.plusDays(7));
        // parse/format
        var fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        String s = now.format(fmt);
        System.out.println("fmt=" + s);
        System.out.println("parsed=" + LocalDateTime.parse(s, fmt));
    }
}
