package loops.BasicLoopsQuestions;

/*
 * Execution Output:
 *
 * Input: 121
 * 121 the number is palindrome
 *
 * Input: 123
 * 123 is not a palindrome number
 *
 * Input: 7
 * 7 the number is palindrome
 *
 * Input: 1221
 * 1221 the number is palindrome
 *
 * Input: 0
 * 0 the number is palindrome
 *
 * Input: -121
 * -121 is not a palindrome number   (negative numbers skip the loop, so rev stays 0)
 */

import java.util.Scanner;

// Checks whether a number reads the same forwards and backwards.
// Time: O(d), where d = number of digits | Space: O(1)
public class palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number to chack wheather is palindrome :- ");
        int n = sc.nextInt();
        int oRg_num = n; // keep a copy, since n gets destroyed in the loop
        int rev = 0;

        // Build the reversed number digit by digit
        while (n > 0) {
            rev = rev * 10 + n % 10; // shift rev left and add the last digit of n
            n /= 10; // drop the last digit of n
        }

        // Palindrome if the reversed number equals the original
        if (oRg_num == rev) {
            System.out.println(oRg_num + " " + "the number is palindrome ");
        } else {
            System.out.println(oRg_num + " " + "is not a palindrome number");
        }
        sc.close();

    }
}
