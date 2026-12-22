/*
**Q1. Clockwise Spiral Traversal of a 3×3 Grid**

Write a Java program to traverse a 3×3 matrix in clockwise spiral order 
using four boundaries (top, bottom, left, right), shrinking them 
after each traversal. Print all elements exactly once.
 */

public class spiralMatrix {
    public static void main(String[] args){
        int[][] arr = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int top = 0, left = 0, right = 2, bottom = 2;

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
