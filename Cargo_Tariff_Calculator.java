/*
Q2. Freight Cargo Multi-Zone Distance and Hazard Tariff
At Continental Haulage, write a Java program to calculate freight 
charges based on destination zone (N = ₹12/kg, S = ₹15/kg, E = ₹18/kg, W = ₹14/kg) 
and shipment weight. Add a 10% heavy-load fee for weight above 50 kg,
₹500 hazardous cargo surcharge, and apply a 1.25 multiplier for 
priority overnight service. Calculate the tariff for a 60 kg hazardous 
priority shipment heading to Zone E.
 */

import java.util.*;
public class Cargo_Tariff_Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char zone = sc.next().charAt(0);
        double weight = sc.nextDouble();
        boolean hazard = sc.nextBoolean();
        boolean priority = sc.nextBoolean();

        double rate = 0;

        switch (zone) {
            case 'N': rate = 12; break;
            case 'S': rate = 15; break;
            case 'E': rate = 18; break;
            case 'W': rate = 14; break;
        }

        double base = weight * rate;
        double heavyFee = weight > 50 ? base * 0.10 : 0;
        double hazardFee = hazard ? 500 : 0;

        double total = base + heavyFee + hazardFee;
 
        if (priority)
            total *= 1.25;

        System.out.printf("Zone Base Charge  : Rs %.2f%n", base);
        System.out.printf("Heavy Fee (10%%) : Rs %.2f%n", heavyFee);
        System.out.printf("Hazard Escort Fee : Rs %.2f%n", hazardFee);
        System.out.printf("Priority Total    : Rs %.2f%n", total);
    }
}