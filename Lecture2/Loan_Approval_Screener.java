package Lecture2;
/*
At ApexCredit Bank, credit officers evaluate loan applicants using 
three factors: credit score (0–900), annual income, and monthly debt-
to-income ratio. Applicants with a credit score below 600 are Rejected. 
Applicants scoring 750 or above with a debt ratio of 40% or less are 
Approved (Prime 9.0%). Applicants scoring between 600 and 749 with a 
debt ratio of 35% or less and annual income of at least Rs 4,00,000 
are Approved (Standard 11.5%). All other applicants require Manual 
Review. Apply these priority screening rules to an applicant with a 
credit score of 780, annual income of Rs 9,00,000, and debt ratio of 
32%, and print the full loan decision label.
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