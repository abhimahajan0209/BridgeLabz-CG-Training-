package Lecture2;
/*
Ques 9: Smart Thermostat Seasonal Energy Mode Selector

At GreenTower Offices, write a Java program to select the air-conditioning 
mode based on the season (`S` for Summer, `W` for Winter) and room temperature.

In Summer: above 28°C = High Cool, 23–28°C = Eco Cool, below 23°C = Fan Only.
In Winter: below 16°C = High Heat, 16–22°C = Eco Heat, above 22°C = Fan Only.

Determine the active mode for Summer at 26°C and display the season, room temperature, and selected mode.
*/

import java.util.*;

public class Thermostat_EnergyMode_Selector {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char season = sc.next().charAt(0);
        double temp = sc.nextDouble();

        String mode;
        String name;

        if (season == 'S') {
            name = "Summer";

            if (temp > 28)
                mode = "High Cool";
            else if (temp >= 23)
                mode = "Eco Cool";
            else
                mode = "Fan Only";

        } else if (season == 'W') {
            name = "Winter";

            if (temp < 16)
                mode = "High Heat";
            else if (temp <= 22)
                mode = "Eco Heat";
            else
                mode = "Fan Only";

        } else {
            System.out.println("Invalid Season");
            return;
        }
        System.out.println("Season: " + name);
        System.out.println("Temp: " + temp + " C");
        System.out.println("Mode: " + mode);
    }
}
