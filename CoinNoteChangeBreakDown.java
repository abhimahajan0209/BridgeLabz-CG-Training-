/*
**Q13. Exact Change Coin & Note Minimum Breakdown**

Write a Java program to calculate change owed (₹2000 − ₹637 = ₹1363) 
and display the minimum number of Indian notes and coins using 
denominations ₹500, ₹200, ₹100, ₹50, ₹20, ₹10, ₹5, ₹2, and ₹1, using 
the greedy approach from highest to lowest.
 */

import java.util.*;

public class CoinNoteChangeBreakDown{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int paid = sc.nextInt();
        int fare = sc.nextInt();

        int change = paid - fare;

        int[] notes = {500, 200, 100, 50, 20, 10, 5, 2, 1};

        System.out.println("Change Owed: Rs " + change);

        for (int note : notes) {
            int count = change / note;

            if (count > 0) {
                System.out.print(note + "x" + count + " | ");
            }

            change = change % note;
        }
    }
}