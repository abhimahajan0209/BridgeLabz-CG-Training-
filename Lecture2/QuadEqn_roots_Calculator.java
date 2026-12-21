package Lecture2;
/*
Engineering tutor Kabir needs to analyse a quadratic equation of the 
form ax² + bx + c = 0, where a ≠ 0. Calculate the discriminant using 
D = b² − 4ac to determine the nature of the roots. If D is greater 
than 0, display two distinct real roots; if D equals 0, display one 
repeated real root; and if D is less than 0, display "Complex (No Real 
Roots)". Print the discriminant, root nature, and real root values 
(if available) to two decimal places. Test the equation with a = 1, 
b = -5, and c = 6.
 */

import java.util.*;

public class QuadEqn_roots_Calculator {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();
        
        if(a == 0) {
            System.out.println("Not a Quadratic Equation");
        }else{
            double D = b * b - 4 * a * c;

            System.out.println("Discriminant : " + D);
        
            if(D > 0){
                double r1 = (-b + Math.sqrt(D)) / (2 * a);
                double r2 = (-b - Math.sqrt(D)) / (2 * a);

                System.out.println("Nature: Two Real Roots");
                System.out.printf("Root 1: %.2f | Root 2: %.2f%n", r1, r2);

            }else if(D == 0){
                double r = -b / (2 * a);

                System.out.println("Nature: Two Equal Real Roots");
                System.out.printf("Root: %.2f%n", r);

            }else{
                System.out.println("Nature: Complex(No Real Roots)");
            }
        }
    }
}
