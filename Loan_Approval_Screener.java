/*
Q5. Three-Factor Loan Approval Risk Tier Screener
At ApexCredit Bank, write a Java program to classify loan applications 
using credit score, annual income, and debt-to-income ratio. Reject 
scores below 600. Approve Prime (9.0%) for scores ≥750 and debt ≤40%. 
Approve Standard (11.5%) for scores 600–749, debt ≤35%, and income 
≥₹4,00,000. All other cases require Manual Review. Test with score 
780, income ₹9,00,000, and debt ratio 32%.
 */

import java.util.*;

public class Loan_Approval_Screener{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int score = sc.nextInt();
        double income = sc.nextInt();
        double debt = sc.nextInt();

        String decision;

        if(score < 600){
            decision = "Rejected";
        }else if(score >= 750 && debt <= 40){
            decision = "Approved (prime 9%)";
        }else if(score >= 600 && score <= 749 && debt <= 35 && income >= 400000){
            decision = "Approved (standard 11%)";
        }else{
            decision = "manual review";
        }
        System.out.println("Loan decision : " + decision);
    }
}