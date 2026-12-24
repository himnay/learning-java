package com.org.java.dates;

import java.time.*;

public class ZonedDateTimeExample {

    public static void main(String[] args) {

        ZonedDateTime zonedDateTime = ZonedDateTime.now(); //gets you this machines TimeZone
        System.out.println("zonedDateTime : " + zonedDateTime);

        ZoneOffset zoneOffset = zonedDateTime.getOffset();
        System.out.println("zoneOffset : " + zoneOffset);

        ZoneId zoneId = zonedDateTime.getZone();
        System.out.println("zoneId : " + zoneId.getId());

        System.out.println("no Of Zones : " + ZoneId.getAvailableZoneIds().size());

        /**
         * The same moment in each zone. Use region names, not CST or EST: a region knows when it switches
         * to daylight saving time.
         */
        System.out.println("Chicago : " + ZonedDateTime.now(ZoneId.of("America/Chicago")));
        System.out.println("Detroit : " + ZonedDateTime.now(ZoneId.of("America/Detroit")));
        System.out.println("Los Angeles : "  + ZonedDateTime.now(ZoneId.of("America/Los_Angeles")));
        System.out.println("Denver : "  + ZonedDateTime.now(ZoneId.of("America/Denver")));

        // A Clock can be replaced by a fixed one in tests
        System.out.println("ZonedDate Time using Clock : "
                + ZonedDateTime.now(Clock.system(ZoneId.of("America/Denver"))));


        /**
         * Local Date time using Zone Id.
         */
        System.out.println("Current Time of the Machine : " + LocalDateTime.now());

        LocalDateTime localDateTime = LocalDateTime.now(ZoneId.of("America/Detroit"));
        System.out.println("Detroit : " + localDateTime);

        LocalDateTime localDateTime1 = LocalDateTime.now(Clock.system(ZoneId.of("America/Detroit")));
        System.out.println("Detroit : " + localDateTime1);

        /**
         * LocalDateTime using Instant
         */
        LocalDateTime localDateTime2 = LocalDateTime.ofInstant(Instant.now(), ZoneId.systemDefault());
        System.out.println("Instant LocalDate time :" +localDateTime2);


        /**
         * Convert LocalDateTime to ZonedDateTime. atZone only attaches the zone, it does not shift the clock time,
         * so use the zone the local time was taken in.
         */
        ZonedDateTime  zonedDateTime1 = localDateTime.atZone(ZoneId.of("America/Detroit"));
        System.out.println("LocalDateTime to Zoned : " + zonedDateTime1);

        ZonedDateTime zonedDateTime2 = Instant.now().atZone(ZoneId.of("America/Chicago"));
        System.out.println("Instant to Zoned : " + zonedDateTime2);

        /**
         * Convert LocalDateTime to OffsetDateTime. A fixed offset does not follow daylight saving time.
         */
        OffsetDateTime offsetDateTime = localDateTime.atOffset(ZoneOffset.ofHours(-5));
        System.out.println("offsetDateTime : " + offsetDateTime);


    }
}
