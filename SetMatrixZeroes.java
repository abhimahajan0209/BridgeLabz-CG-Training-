/*
Q21. Grid Row-Zero Cleaner (Without Chain Reaction) - Given a 3x3 grid 
[[1,1,1],[1,0,1],[1,1,1]], set every row and column containing an 
original 0 to 0 without cascading. First record zero rows and columns
separately, then apply zeroing in a second pass and print the 
updated grid.

Sample Output:
[1, 0, 1]
[0, 0, 0]
[1, 0, 1]
 */

import java.util.*;

public class SetMatrixZeroes {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        int[][] arr = new int[n][m];

        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                arr[i][j] = sc.nextInt();
            }
        }
        boolean[] row = new boolean[n];
        boolean[] col = new boolean[m];

        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(arr[i][j] == 0){
                    row[i] = true;
                    col[j] = true;
                }
            }
        }
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(row[i] || col[j]){
                    arr[i][j] = 0;
                }
            }
        }
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
