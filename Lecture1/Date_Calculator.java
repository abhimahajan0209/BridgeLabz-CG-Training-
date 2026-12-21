package Lecture1;
/*
At Meridian Bank, clerk Vikram needs to calculate tomorrow's exact 
calendar date from a given day, month, and year. The program must 
correctly handle 31-day months, 30-day months, leap-year February 
(29 days) and non-leap-year February (28 days). It must also handle 
year rollover, where December 31 changes to January 1 of the next 
year. Calculate the next calendar date starting from 28-02-2024 and 
display the result in DD-MM-YYYY format.
 */

import java.util.*;

public class Date_Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int day = sc.nextInt();
        int month = sc.nextInt();
        int year = sc.nextInt();

        int days = 31;

        if (month == 4 || month == 6 || month == 9 || month == 11)
            days = 30;
        else if (month == 2) {
            if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0))
                days = 29;
            else
                days = 28;
        }
        if (day < days)
            day++;
        else {
            day = 1;
            if (month == 12) {
                month = 1;
                year++;
            } else
                month++;
        }
        System.out.printf("Next Date: %02d-%02d-%04d%n", day, month, year);
    }
}