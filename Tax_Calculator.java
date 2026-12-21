/*
Q1. Annual Personal Income Tax Progressive Slab Calculator
At Summit Advisory, write a Java program to calculate annual income 
tax using four progressive slabs: up to ₹3,00,000 at 0%, ₹3,00,001–₹7,00,000 
at 5%, ₹7,00,001–₹12,00,000 at 10%, and above ₹12,00,000 at 15%. Add 
4% health-and-education cess on the base tax. Calculate base tax, 
cess, total tax, and net take-home income for an annual income of 
₹14,00,000.
 */

import java.util.*;
public class Tax_Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double income = sc.nextDouble();
        double tax = 0;

        if (income > 1200000)
            tax = 70000 + (income - 1200000) * 0.15;
        else if (income > 700000)
            tax = 20000 + (income - 700000) * 0.10;
        else if (income > 300000)
            tax = (income - 300000) * 0.05;

        double cess = tax * 0.04;
        double totalTax = tax + cess;
        double netIncome = income - totalTax;

        System.out.printf("Base Tax : Rs %.2f%n", tax);
        System.out.printf("Cess (4%%) : Rs %.2f%n", cess);
        System.out.printf("Total Tax : Rs %.2f%n", totalTax);
        System.out.printf("Net Take-Home : Rs %.2f%n", netIncome);
    }
}