/*
### **Question 11: Bank Deposit Batch Filter**

Write a Java program to process a deposit list `[500, 0, 1200, 99999, 
300]`. Skip canceled slips (`0`) using `continue` and immediately 
stop processing using `break` when the emergency freeze code (`99999`
) appears. Print skipped slips, the freeze warning, and the total 
valid cash audited before the freeze.
 */


public class BankBatchFilter {
    public static void main(String[] args) {

        int[] a = {500, 0, 1200, 99999, 300};
        int sum = 0;

        for (int i = 0; i < a.length; i++) {

            if (a[i] == 0) {
                System.out.println("Skipped canceled slip");
                continue;
            }
            if (a[i] == 99999) {
                System.out.println("Emergency freeze triggered!");
                break;
            }
            sum += a[i];
        }
        System.out.println("Audited Valid Total: Rs " + sum);
    }
}
