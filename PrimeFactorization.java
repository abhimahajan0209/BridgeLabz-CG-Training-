/*
Question 10: Prime Factorization
Write a Java program to find all prime factors of a given positive 
number in ascending order, including repeated factors.
 */

import java.util.*;

public class PrimeFactorization {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        System.out.print("Prime Factors of " + n + ": [");

        for (int i = 2; i <= n; i++) {
            while (n % i == 0) {
                System.out.print(i);
                n = n / i;

                if (n > 1) {
                    System.out.print(", ");
                }
            }
        }
        System.out.println("]");
    }
}