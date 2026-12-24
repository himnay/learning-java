package com.org.java.dates;

import java.time.*;

public class InstantExample {

    public static void main(String[] args) {

        Instant instant = Instant.now(); // a point on the UTC time line, meant for machines
        System.out.println(instant);

        // The epoch is 1970-01-01T00:00:00Z. One day has 86400 seconds.
        System.out.println("getEpochSecond  : " +instant.getEpochSecond()); // seconds since the epoch
        // Instant has no getYear() or getMonth(): convert it with atZone(...) first.

        Instant instant1  =Instant.ofEpochMilli(0);
        System.out.println("instant1 : " + instant1); // 1970-01-01T00:00:00Z

        Instant instant2 = Instant.now();

        Duration duration = Duration.between(instant,instant2);
        System.out.println("getNano : " + duration.getNano());
    }
}
