package TimeFormatTest;
import java.io.FileNotFoundException;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.time.*;

public class TimeFormatTest {
    public static void main(String[] args) throws FileNotFoundException {
        LocalDateTime dateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd,MM,yyyy HH:mm");
        String datetime = dateTime.format(formatter);
        System.out.println(formatter.format(dateTime));
    }
}
