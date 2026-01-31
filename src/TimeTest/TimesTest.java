package TimeTest;

import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalQueries;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.stream.Collectors;

class UnsupportedFormatException extends Exception {
    public UnsupportedFormatException(String message) {
        super(message);
    }
}

class InvalidTimeException extends Exception {
    public InvalidTimeException(String message) {
        super(message);
    }
}

interface TimeManipulation {
    void changeTimes();
}


class TimeTable implements TimeManipulation {
    ArrayList<LocalTime> times = new ArrayList<>();

    void readTimes(InputStream inputStream) throws UnsupportedFormatException, InvalidTimeException {
        Scanner scanner = new Scanner(inputStream);

        while (scanner.hasNextLine()) {
            String[] line = scanner.nextLine().split(" ");
            for (String l : line) {
                String[] time = l.split("[.:]");
                if (time.length == 1)
                    throw new UnsupportedFormatException(time[0]);
                int hours = Integer.parseInt(time[0]);
                int minutes = Integer.parseInt(time[1]);
                if (hours < 0 || hours > 23 || minutes < 0 || minutes > 60) {
                    throw new InvalidTimeException(hours+":"+minutes);
                }
                LocalTime t = LocalTime.of(Integer.parseInt(time[0]), Integer.parseInt(time[1]));
                times.add(t);
            }

        }
    }

    void writeTimes(OutputStream os, TimeFormat format) {
        PrintWriter writer = new PrintWriter(os);

        times = times.stream()
                .sorted()
                .collect(Collectors.toCollection(ArrayList::new));

        if (format == TimeFormat.FORMAT_24) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
            for (LocalTime t : times) {
                writer.println(formatter.format(t));
            }
        }

        if (format == TimeFormat.FORMAT_AMPM) {
            DateTimeFormatter formatter12 = DateTimeFormatter.ofPattern("h:mm");

            for (LocalTime t : times) {
                int hour = t.getHour();
                int minute = t.getMinute();
                String suffix;
                int displayHour;

                if (hour == 0) {
                    displayHour = 12;
                    suffix = "AM";
                } else if (hour < 12) {
                    displayHour = hour;
                    suffix = "AM";
                } else if (hour == 12) {
                    displayHour = 12;
                    suffix = "PM";
                } else {
                    displayHour = hour - 12;
                    suffix = "PM";
                }

                String formatted = String.format("%d:%02d %s", displayHour, minute, suffix);
                writer.println(formatted);
            }
        }

        writer.flush();
    }

    @Override
    public void changeTimes() {

    }
}

public class TimesTest {

    public static void main(String[] args) {
        TimeTable timeTable = new TimeTable();
        try {
            timeTable.readTimes(System.in);
        } catch (UnsupportedFormatException e) {
            System.out.println("UnsupportedFormatException: " + e.getMessage());
        } catch (InvalidTimeException e) {
            System.out.println("InvalidTimeException: " + e.getMessage());
        }
        System.out.println("24 HOUR FORMAT");
        timeTable.writeTimes(System.out, TimeFormat.FORMAT_24);
        System.out.println("AM/PM FORMAT");
        timeTable.writeTimes(System.out, TimeFormat.FORMAT_AMPM);
    }

}

enum TimeFormat {
    FORMAT_24, FORMAT_AMPM
}