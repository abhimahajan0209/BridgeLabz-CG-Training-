/*
Q4. Pascal's Triangle (5 Rows)
Generate the first 5 rows of Pascal's Triangle. Each row starts and 
ends with 1, while every inner element is the sum of the two elements
directly above it.
 */

import java.util.*;
public class PascalTriangle {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int numRows = sc.nextInt();

        List<List<Integer>> l1 = new ArrayList<>();

        for(int i = 0; i < numRows; i++){
            List<Integer> row = new ArrayList<>();

            for(int j = 0; j <= i; j++){
                if(j == 0 || j == i){
                    row.add(1);
                }else{
                    int sum = l1.get(i - 1).get(j - 1) + l1.get(i - 1).get(j);
                    row.add(sum);
                }
            }
            l1.add(row);
        }
        for(List<Integer> row : l1){
            for(int num : row){
                System.out.print(num + " ");
            }
            System.out.println();
        }
    }
}
