package Lecture2;
/*
Ques 8: Warehouse Four-Corner Overlap Rectangle Checker

At MegaBay Storage, two rectangular zones are defined by their 
bottom-left and top-right coordinates. Write a Java program to check 
whether the two rectangles overlap. Calculate the overlapping width 
and height using the minimum and maximum coordinates. If both width 
and height are greater than zero, report that the zones overlap and 
calculate the overlapping area in square meters; otherwise, report 
no overlap. Test Zone 1 from (0,0) to (5,5) and Zone 2 from (3,3) to 
(8,8).
*/

import java.util.*;

public class Warehouse_Rectangle_Overlap_Cal{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int x1 = sc.nextInt();
        int y1 = sc.nextInt();
        int x2 = sc.nextInt();
        int y2 = sc.nextInt();

        int x3 = sc.nextInt();
        int y3 = sc.nextInt();
        int x4 = sc.nextInt();
        int y4 = sc.nextInt();

        int width = Math.min(x2, x4) - Math.max(x1, x3);
        int height = Math.min(y2, y4) - Math.max(y1, y3);

        if (width > 0 && height > 0) {
            int area = width * height;
            System.out.println("Zones Overlap: Yes");
            System.out.println("Overlap Area: " + area + " sq.m");
        } else {
            System.out.println("Zones Overlap: No");
        }
    }
}