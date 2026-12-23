/*

Q7. Stock Price Single Buy-Then-Sell Best Profit: Given daily stock 
prices [70, 15, 50, 30, 65, 40], find the maximum profit by buying 
on one day and selling on a strictly later day. Track the minimum 
buying price and update the maximum profit. If no profit is possible, 
return 0. Print the best profit along with buy and sell prices.

Sample Output: Best Trade Profit: Rs 50 (Buy @ Rs 15, Sell @ Rs 65)
*/
import java.util.*;

public class MaximumStockBuySell {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] arr = new int[n];
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }

        int min = arr[0];
        int maxProfit = 0;
        int buy = 0, sell = 0;

        for(int i = 1; i < n; i++){
            int profit = arr[i] - min;

            if(profit > maxProfit){
                maxProfit = profit;
                buy = min;
                sell = arr[i];
            }
            min = Math.min(min, arr[i]);
        }
        System.out.println("Best Trade Porfit: Rs " + maxProfit + " (Buy @ Rs " + buy + ", Sell @ Rs " + sell + ")");
    }
}
