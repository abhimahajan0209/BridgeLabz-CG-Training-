/*
**Q18. Matrix Saddle Point Finder**

Write a Java program to find the saddle point in a 3×3 matrix. An 
element is a saddle point if it is the minimum in its row and maximum 
in its column. Print its value and 1-based position.
 */

import java.util.*;

public class SaddlePoint {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[][] arr = new int[n][n];
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                arr[i][j] = sc.nextInt();
            }
        }
        boolean found = false;

        for(int i = 0; i < n; i++){
            int min = arr[i][0];
            int col = 0;

            for(int j = 1; j < n; j++){
                if(arr[i][j] < min){
                    min = arr[i][j];
                    col = j;
                }
            }
            boolean isMax = true;

            for(int k = 0; k < n; k++){
                if(arr[k][col] > min){
                    isMax = false;
                    break;
                }
            }
            if(isMax){
                System.out.println("Saddle Point: " + min + " at (Row " + (i + 1) + ", Col " + ")");
                found = true;
            }
        }
        if(!found){
            System.out.println("No Saddle Point found");
        }
    }
}
