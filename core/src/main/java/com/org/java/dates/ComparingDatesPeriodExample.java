package com.org.java.dates;

import java.time.LocalDate;
import java.time.Period;

public class ComparingDatesPeriodExample {

    public static void main(String[] args) {

        LocalDate  localDate = LocalDate.of(2018,01,01);
        LocalDate  localDate1 = LocalDate.of(2018,12,31);

        /**
         * until - Period
         */
        Period period = localDate.until(localDate1);
        System.out.println("getDays : " + period.getDays()); // 30, the days left over after the 11 whole months
        System.out.println("getMonths : " + period.getMonths()); // 11, from 1 January to 1 December

        Period period1 = Period.ofDays(10);
        System.out.println("getDays : " + period1.getDays());
        Period period2 = Period.ofYears(20);
        System.out.println("getYears : " + period2.getYears());
        System.out.println("toTotalMonths : " + period2.toTotalMonths());
        System.out.println("getDays : " + period2.getDays()); // 0: a Period keeps years, months and days apart

        Period period3 = Period.between(localDate, localDate1);
        System.out.println("getDays : " +period3.getDays());
        System.out.println("getMonths : " +period3.getMonths());
        System.out.println("getYears : " +period3.getYears());



    }
}
