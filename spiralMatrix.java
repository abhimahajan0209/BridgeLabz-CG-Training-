/*
**Q16. Clockwise Spiral Traversal of a 3×3 Grid**

Write a Java program to traverse a 3×3 matrix in clockwise spiral order 
using four boundaries (top, bottom, left, right), shrinking them 
after each traversal. Print all elements exactly once.
 */

import java.util.*;

public class spiralMatrix {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[][] arr = new int[n][n];

        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                arr[i][j] = sc.nextInt();
            }
        }

        int top = 0, left = 0, right = n - 1, bottom = n - 1;

        while(top <= bottom && left <= right){

            for(int i = left; i <= right; i++){
                System.out.print(arr[top][i] + " ");
            }
            top++;

            for(int i = top; i <= bottom; i++){
                System.out.print(arr[i][right] + " ");
            }
            right--;

            if(top <= bottom){
                for(int i = right; i >= left; i--){
                    System.out.print(arr[bottom][i] + " ");
                }
                bottom--;
            }
            if(left <= right){
                for(int i = bottom; i >= top; i--){
                    System.out.print(arr[i][left] + " ");
                }
                left++;
            }
        }
        System.out.println();
    }
}
