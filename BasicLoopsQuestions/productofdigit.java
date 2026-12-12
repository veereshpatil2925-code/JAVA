package loops.BasicLoopsQuestions;

/*
 * Execution Output:
 * Input: 1234  -> Output: 24   (1 * 2 * 3 * 4)
 * Input: 505   -> Output: 0    (contains a 0 digit)
 * Input: 7     -> Output: 7    (single digit)
 * Input: 0     -> Output: 0    (handled before the loop)
 * Input: -23   -> Output: 6    (sign removed with Math.abs)
 * Input: -123  -> Output: 6    (sign removed with Math.abs)
 */

import java.util.Scanner;

/*
 * Problem: Find the product of all digits of a number.
 * Approach: Repeatedly take the last digit (num % 10), multiply it into
 *           the product, and remove it (num / 10) until num becomes 0.
 * Edge cases: 0 -> 0, negative numbers use their absolute value.
 */
public class productofdigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        // Special case: for 0 the loop never runs, so print 0 and stop
        if (num == 0) {
            System.out.println(0);
            sc.close();
            return;
        }

        // Remove the sign so negative input gives positive digits
        num = Math.abs(num);

        int product = 1; // start at 1, since starting at 0 would make the result always 0

        // Extract digits one by one from the right
        while (num != 0) {
            int digit = num % 10; // get the last digit
            num /= 10;            // drop the last digit
            product *= digit;     // multiply it into the product
        }

        System.out.println(product);
        sc.close();
    }

}
