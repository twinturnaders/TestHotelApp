package edu.wgu.d387_sample_code.convertor;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class timeZoneHelper {

    public static String convertPresentationTime(String localDateTimeStr) {
        String sep = "<br/>";
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        ZonedDateTime etTime = ZonedDateTime.of(
                java.time.LocalDateTime.parse(localDateTimeStr, formatter),
                ZoneId.of("America/Denver")
        );
        ZonedDateTime mtTime = etTime.withZoneSameInstant(ZoneId.of("America/New_York"));
        ZonedDateTime utcTime = etTime.withZoneSameInstant(ZoneId.of("UTC"));

        return " Presentation Date: " + etTime.format(DateTimeFormatter.ofPattern("MM-dd-yyyy")) + (" @ ")+

                 mtTime.format(DateTimeFormatter.ofPattern("hh:mm a z")) + " | " +

                 etTime.format(DateTimeFormatter.ofPattern("hh:mm a z")) + " | " +

                utcTime.format(DateTimeFormatter.ofPattern("MM-dd hh:mm a z"));
    }
}