package Lecture3;
/*
Ques 10: Combined Access Rights Checker

At ArchiveVault, numeric permission codes represent three access 
rights: View = 1, Edit = 2, and Delete = 4. Write a Java program to 
check each permission independently using bitwise AND (`&`) and display 
Yes or No for each right. Test the program with permission code 5.
 */


import java.util.*;

public class RightsChecker{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int perm_Code = sc.nextInt();

        String view = (perm_Code & 1) != 0 ? "Yes" : "No";
        String edit = (perm_Code & 2) != 0 ? "Yes" : "No";
        String delete = (perm_Code & 4) != 0 ? "Yes" : "No";

        System.out.println("Code " + perm_Code + " -> View: " + view + " | Edit: " + edit + " | Delete: " + delete);
    }
}