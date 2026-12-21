/*
Q12. Water Supply Meter Tiered Commercial Bill
At CityWater, write a Java program to calculate a commercial water 
bill using progressive rates: first 20 kL at ₹15/kL, next 30 kL at 
₹28/kL, and usage above 50 kL at ₹42/kL. Apply a ₹100 conservation 
rebate for usage below 15 kL or a 12% water-stress levy on the usage 
charge for usage above 60 kL. Calculate the usage charge, rebate or 
levy, and total bill for consumption of 65 kL.
 */


import java.util.*;

public class WaterBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int usage = sc.nextInt();
        double charge;

        if (usage <= 20)
            charge = usage * 15;
        else if (usage <= 50)
            charge = 20 * 15 + (usage - 20) * 28;
        else
            charge = 20 * 15 + 30 * 28 + (usage - 50) * 42;

        double rebate = 0;
        double levy = 0;

        if (usage < 15)
            rebate = 100;
        else if (usage > 60)
            levy = charge * 0.12;

        double total = charge + levy - rebate;

        System.out.printf("Usage Charge: Rs %.2f%n", charge);
        System.out.printf("Levy: Rs %.2f%n", levy);
        System.out.printf("Total Bill: Rs %.2f%n", total);
    }
}
