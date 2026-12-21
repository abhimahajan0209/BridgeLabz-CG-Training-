package Lecture1;
/*
At Continental Haulage, dispatchers calculate freight charges based 
on the destination zone ('N' = North Rs 12/kg, 'S' = South Rs 15/kg, 
'E' = East Rs 18/kg, 'W' = West Rs 14/kg). The zone base charge is 
calculated by multiplying the shipment weight by the applicable zone 
rate. Shipments weighing over 50 kg incur a 10% heavy-load handling 
fee on the base charge, while hazardous cargo adds a flat Rs 500.00 
safety escort surcharge. If priority overnight service is selected, 
multiply the combined charge by 1.25. Calculate the full freight 
tariff for a 60 kg hazardous priority shipment heading to Zone 'E'. 
Display the zone base charge, heavy fee (10%), hazard escort fee, 
and final priority total. 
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