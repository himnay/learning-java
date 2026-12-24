package com.org.java.dates;

import java.time.*;
import java.time.temporal.ChronoUnit;
import java.time.temporal.UnsupportedTemporalTypeException;

public class ComparingTimesDurationExample {

    public static void main(String[] args) {

        LocalTime localTime = LocalTime.of(7,20);

        LocalTime localTime1 = LocalTime.of(8,20);

        long minutesDiff= localTime.until(localTime1,ChronoUnit.MINUTES); // the end time is always exclusive
        System.out.println("until Minutes Diff : " + minutesDiff);

        Duration duration = Duration.between(localTime,localTime1);
        System.out.println("duration  : " +  duration.toMinutes());

        Duration duration1 = Duration.ofHours(3);
        System.out.println(duration1.toMinutes());

        Duration duration2 = Duration.ofMinutes(3);
        System.out.println(duration2.toMinutes());


        /**
         * LocalDateTime
         */
        LocalDateTime localDateTime = LocalDateTime.now();
        LocalDateTime localDateTime1 = LocalDateTime.of(2018,8,13,23,59);

        Duration duration3 = Duration.between(localDateTime,localDateTime1);

        System.out.println(duration3.toDays());

        /**
         * LocalDate has no time part, so Duration.between throws. Count days with ChronoUnit instead.
         */

        LocalDate localDate = LocalDate.now();
        LocalDate localDate1 = LocalDate.of(2018, 8,13);

        try {
            Duration.between(localDate,localDate1);
        } catch (UnsupportedTemporalTypeException e) {
            System.out.println("Duration.between on LocalDate : " + e.getMessage());
        }
        System.out.println("days between : " + ChronoUnit.DAYS.between(localDate,localDate1)); // negative: 2018 is in the past
    }
}
