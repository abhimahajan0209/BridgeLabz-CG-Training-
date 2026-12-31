/*
Q20. Daily Profit Best Unbroken Streak Total: Shop owner Harish 
records daily net profit/loss across 8 days: [-2, 1, -3, 4, -1, 2, 1, -5]. 
Find the highest combined total earned across any single unbroken 
run of consecutive days using Kadane's Algorithm. Choose max(current 
day, running streak + current day) and update the maximum streak sum.

Sample Output: Best Unbroken Streak Total: 6
*/

import java.util.*;
public class MaximumSubarraySum {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] arr = new int[n];
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }

        int curr = arr[0];
        int max = arr[0];

        for(int i = 1; i < n; i++){
            curr = Math.max(arr[i], curr + arr[i]);

            max = Math.max(curr, max);
        }
        System.out.println("Best Unbroken Streak Total: " + max);
    }
}
