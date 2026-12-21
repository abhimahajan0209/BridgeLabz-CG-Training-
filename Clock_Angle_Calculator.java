/*
Q4. Clock Angle Between Hour and Minute Hands
At Heritage Clockmakers, write a Java program to calculate the 
smaller angle (0–180 degrees) between the hour and minute hands of a 
clock. Use hour angle = (hour % 12) * 30 + minute * 0.5 and minute 
angle = minute * 6. Calculate the smaller angle for 3:30.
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