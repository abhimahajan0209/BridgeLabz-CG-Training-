/*
**Q15. Parcel Delivery Priority Score Assigner**

Write a Java program to calculate a parcel's priority score by 
adding points for fragile (+40), perishable (+50), express (+30), 
and distance over 200 km (+20). Assign a tier: 80 or above = Tier-1 
Urgent, 40–79 = Tier-2 Fast, below 40 = Tier-3 Standard. Test with a 
fragile, express parcel travelling 250 km (non-perishable).
 */

import java.util.*;
public class DeliveryScoreAssigner {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        boolean fragile = sc.nextBoolean();
        boolean perishable = sc.nextBoolean();
        boolean express = sc.nextBoolean();
        int distance = sc.nextInt();
        
        int score = 0;

        if(fragile){
            score += 40;
        }
        if(perishable){
            score += 50;
        }
        if(express){
            score += 30;
        }
        if(distance > 200){
            score += 20;
        }

        String tier;
        if(score >= 80){
            tier = "Tier-1 Urgent";
        }
        else if(score >= 40){
            tier = "Tier-2 Fast";
        }
        else{
            tier = "Tier-3 Standard";
        }
        System.out.println("Priority Score: " + score + " | Tier: " + tier);
    }
}
