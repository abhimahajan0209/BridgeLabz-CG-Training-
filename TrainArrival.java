/*
**Q14. Train Arrival Time Calculator With Day Rollover**

Write a Java program to calculate a train's arrival time by adding 
travel duration (in minutes) to its 24-hour departure time (HH:MM). 
Calculate the number of days ahead and display the arrival time in 
HH:MM format. Test with departure 22:45 and duration 195 minutes.
 */

import java.util.*;
public class TrainArrival {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int hour = sc.nextInt();
        int minute = sc.nextInt();
        int duration = sc.nextInt();

        int totalMins = hour * 60 + minute + duration;

        int days = totalMins / 1440;
        int remaining = totalMins % 1440;

        int arrivalHour = remaining / 60;
        int arrivalMin = remaining % 60;

        System.out.printf("Arrival Time: %02d:%02d (+%d day)%n", arrivalHour, arrivalMinute, days);
    }
}
