/*
Q11. University Ending Score & Honors Standing Converter
At Meridian Institute, write a Java program to calculate the average 
percentage and 10-point score from three subject marks out of 100. 
Any subject mark below 40 results in Fail. A score ≥8.5 with every 
subject mark ≥50 earns First Division with Distinction; score ≥6.0 
earns First Division; score ≥4.0 earns Pass; otherwise Fail. Test 
with marks 92, 88, and 90. Display percentage, score, and academic 
standing.
 */


import java.util.*;

public class ScoreConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int m1 = sc.nextInt();
        int m2 = sc.nextInt();
        int m3 = sc.nextInt();

        double per = (m1 + m2 + m3) / 3.0;
        double score = per / 10.0;

        String standing;

        if (m1 < 40 || m2 < 40 || m3 < 40)
            standing = "Fail";
        else if (score >= 8.5 && m1 >= 50 && m2 >= 50 && m3 >= 50)
            standing = "First Division with Distinction";
        else if (score >= 6.0)
            standing = "First Division";
        else if (score >= 4.0)
            standing = "Pass";
        else
            standing = "Fail";

        System.out.printf("Percentage: %.2f%%%n", per);
        System.out.printf("Score: %.2f/10%n", score);
        System.out.println("Standing: " + standing);
    }
}
