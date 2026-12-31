/*
Q19. Pascal's Triangle (5 Rows)
Generate the first 5 rows of Pascal's Triangle. Each row starts and 
ends with 1, while every inner element is the sum of the two elements
directly above it.
 */

import java.util.*;
public class PascalTriangle {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int numRows = sc.nextInt();

        List<Integer> prev = new ArrayList<>();
        for (int i = 0; i < numRows; i++) {

            List<Integer> curr = new ArrayList<>();
            for (int j = 0; j <= i; j++) {

                if (j == 0 || j == i)
                    curr.add(1);
                else
                    curr.add(prev.get(j-1) + prev.get(j));
            }
            for (int num : curr) {
                System.out.print(num + " ");
            }
            System.out.println();
            prev = curr;
        }
    }
}
