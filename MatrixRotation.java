/*
**Q17. 90-Degree Clockwise Matrix Rotation**

Write a Java program to rotate a 3×3 matrix 90 degrees clockwise in 
place using transpose (swap rows and columns) followed by reversing 
each row. Print the rotated matrix.
 */

import java.util.*;

public class MatrixRotation{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[][] arr = new int[n][n];

        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                arr[i][j] = sc.nextInt();
            }
        }
        for(int i = 0; i < n; i++){
            for(int j = i + 1; j < n; j++){
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }
        for(int i = 0; i < n; i++){
            int left = 0, right = n - 1;

            while(left < right){
                int temp = arr[i][left];
                arr[i][left] = arr[i][right];
                arr[i][right] = temp;

                left++;
                right--;
            }
        }
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                System.out.println(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}