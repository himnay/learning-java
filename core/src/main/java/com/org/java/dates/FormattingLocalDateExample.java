package com.org.java.dates;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class FormattingLocalDateExample {

    public static void parseLocalDate(){
        /**
         * Using system defined format
         */
        String date = "2018-04-28";
        LocalDate localDate0 =  LocalDate.parse(date);
        System.out.println("localDate0 : " + localDate0);
        LocalDate localDate = LocalDate.parse(date,DateTimeFormatter.ISO_LOCAL_DATE); //ISO_DATE is the same
        System.out.println("localDate " + localDate);

        String isoDate = "20180428";
        System.out.println("BASIC_ISO_DATE : " +LocalDate.parse(isoDate,DateTimeFormatter.BASIC_ISO_DATE));


        /**
         * Custom format
         */
        String date1 = "2018|04|28";
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy|MM|dd");
        LocalDate localDate1 = LocalDate.parse(date1,dateTimeFormatter);
        System.out.println("localDate1 : " + localDate1);

        String date2 = "2018*04*28";
        DateTimeFormatter dateTimeFormatter1 = DateTimeFormatter.ofPattern("uuuu*MM*dd");
        LocalDate localDate2 = LocalDate.parse(date2,dateTimeFormatter1);
        System.out.println("localDate2 : " + localDate2);
    }

    public static void formatLocalDate(){
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("uuuu|MM|dd");
        LocalDate localDate = LocalDate.of(2018, 12, 31);
        System.out.println("formattedDate : " + localDate.format(dateTimeFormatter)); // 2018|12|31

        // Wrong way: YYYY is the week-based year. 31 Dec 2018 falls in week 1 of 2019, so the year is off by one.
        DateTimeFormatter weekBasedYear = DateTimeFormatter.ofPattern("YYYY|MM|dd", Locale.US);
        System.out.println("wrong year with YYYY : " + localDate.format(weekBasedYear)); // 2019|12|31

    }

    public static void main(String[] args) {
        parseLocalDate();
        formatLocalDate();

    }

}
