package Lecture1;
/*At Summit Advisory, tax consultant Priya prepares quick annual tax estimates 
for salaried clients. Under a four-band progressive tax schedule, income up to 
Rs 3,00,000 is tax-free (0%), income between Rs 3,00,001 and Rs 7,00,000 is taxed
at 5%, income between Rs 7,00,001 and Rs 12,00,000 is taxed at 10%, and every
rupee above Rs 12,00,000 is taxed at 15%. A 4% health-and-education cess applies
on top of the calculated base tax. Calculate the exact base tax, 4% cess, total 
annual tax, and net take-home income for a client earning Rs 14,00,000.00. Print
all four values in the specified format: Base Tax, Cess (4%), Total Tax, and Net 
Take-Home.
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