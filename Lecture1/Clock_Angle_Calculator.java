package Lecture1;
/*
At Heritage Clockmakers, calculate the smaller angle (0–180 degrees) 
between the hour and minute hands of an analog clock for a given hour
and minute. The hour hand angle is calculated as `(hour % 12) * 30 + 
minute * 0.5`, and the minute hand angle as `minute * 6`. Find the 
absolute difference between the two angles and subtract it from 360 
if it exceeds 180. Display the smaller angle in degrees for the given
time, 3:30.
 */


import java.util.*;

public class Clock_Angle_Calculator{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        int hour = sc.nextInt();
        int min = sc.nextInt();

        double hAngle = (hour % 12) * 30 + min * 0.5;
        double mAngle = min * 6;

        double angle = Math.abs(hAngle - mAngle);

        if(angle > 180){
            angle = 360 - angle;
        }
        System.out.printf("Smaller Hand Angle -> %.1f degrees%n", angle);
    }
}