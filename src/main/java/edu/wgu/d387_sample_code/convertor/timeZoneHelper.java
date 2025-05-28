package edu.wgu.d387_sample_code.convertor;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class timeZoneHelper {

    public static String convertPresentationTime(String localDateTimeStr) {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        ZonedDateTime etTime = ZonedDateTime.of(
                java.time.LocalDateTime.parse(localDateTimeStr, formatter),
                ZoneId.of("America/Denver")
        );
        ZonedDateTime mtTime = etTime.withZoneSameInstant(ZoneId.of("America/New_York"));
        ZonedDateTime utcTime = etTime.withZoneSameInstant(ZoneId.of("UTC"));

        return "Upcoming Presentation Time:\n" +

                "Mountain Time: " + mtTime.format(DateTimeFormatter.ofPattern("hh:mm a z")) + " | " +

                "Eastern Time: " + etTime.format(DateTimeFormatter.ofPattern("hh:mm a z")) + " | " +

                "UTC: " + utcTime.format(DateTimeFormatter.ofPattern("hh:mm a z"));
    }
}