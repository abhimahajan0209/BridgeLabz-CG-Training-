/*
Q7. Hotel Room Tariff With Season, Weekend & Breakfast Rules
At LakeView Resort, write a Java program to calculate hotel charges 
using room rates: Standard (S) = ₹2,500, Deluxe (D) = ₹4,000, and 
Suite (U) = ₹7,000 per night. Add 25% to the base rate during peak 
season, ₹500 per weekend night, and ₹350 per night for breakfast. 
Calculate the nightly rate and total bill for a 3-night Peak-season 
Weekend Deluxe room with breakfast.
 */

import java.util.*;

public class HotelTariff_Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char room = sc.next().charAt(0);
        int nights = sc.nextInt();
        boolean peak = sc.nextBoolean();
        boolean weekend = sc.nextBoolean();
        boolean breakfast = sc.nextBoolean();

        double rate = 0;

        if (room == 'S')
            rate = 2500;
        else if (room == 'D')
            rate = 4000;
        else if (room == 'U')
            rate = 7000;
        else {
            System.out.println("Invalid Room Type");
            return;
        }
        if (peak)
            rate += rate * 0.25;

        if (weekend)
            rate += 500;

        if (breakfast)
            rate += 350;

        double total = rate * nights;

        System.out.printf("Nightly Rate: Rs %.2f%n", rate);
        System.out.printf("Total Bill: Rs %.2f%n", total);
    }
}