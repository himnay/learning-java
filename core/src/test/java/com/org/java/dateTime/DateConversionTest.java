package com.org.java.dateTime;

import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class DateConversionTest {

    @Test
    void dateToLocalDate_dependsOnTheZone() {
        // A Date is a moment on the time line. Which calendar day it is depends on the zone.
        Date date = Date.from(Instant.parse("2020-06-15T23:30:00Z"));
        assertEquals(LocalDate.of(2020, 6, 15), date.toInstant().atZone(ZoneId.of("UTC")).toLocalDate());
        assertEquals(LocalDate.of(2020, 6, 16), date.toInstant().atZone(ZoneId.of("Asia/Tokyo")).toLocalDate());
    }

    @Test
    void localDateToDate_roundTrips() {
        LocalDate original = LocalDate.of(2020, 6, 15);
        Date date = Date.from(original.atTime(LocalTime.NOON).atZone(ZoneId.systemDefault()).toInstant());
        LocalDate converted = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        assertEquals(original, converted);
    }

    @Test
    void sqlDateToLocalDate_preservesDate() {
        LocalDate localDate = LocalDate.of(2020, 6, 15);
        java.sql.Date sqlDate = java.sql.Date.valueOf(localDate);
        assertEquals(localDate, sqlDate.toLocalDate());
        assertEquals("2020-06-15", sqlDate.toString());
    }

    @Test
    void localDateToSqlDate_roundTrips() {
        LocalDate original = LocalDate.of(2021, 12, 31);
        java.sql.Date sqlDate = java.sql.Date.valueOf(original);
        assertEquals(original, sqlDate.toLocalDate());
    }
}
