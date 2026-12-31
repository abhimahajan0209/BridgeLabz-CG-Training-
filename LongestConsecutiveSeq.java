/*
Q23. Number Line Longest Consecutive Run Spotter: Given an unsorted 
array [100, 4, 200, 1, 3, 2], find the length of the longest 
consecutive sequence of whole numbers. Ignore duplicates and count 
consecutive numbers differing by 1.

Sample Output: Longest Consecutive Run Length: 4
*/
import java.util.*;

public class LongestConsecutiveSeq {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] arr = new int[n];
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        Arrays.sort(arr);
        int count = 1, max = 1;

        for(int i = 1; i < n; i++){
            if(arr[i] == arr[i - 1]){
                continue;
            }
            if(arr[i] == arr[i - 1] + 1){
                count++;
            }else{
                count = 1;
            }
            max = Math.max(max, count);
        }
        System.out.println("Longest Consecutive Run Length: " + max);
    }
}
