/*
Q10. Combined Access Rights Checker (View, Edit, Delete)
At ArchiveVault, write a Java program to check three permission 
rights using bitwise AND (&): View = 1, Edit = 2, and Delete = 4. 
Test each permission independently and display Yes or No. Test with 
permission code 5.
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