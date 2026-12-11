package loops.BasicLoopsQuestions;

/*
 * Check Prime or Not
 * A prime number is greater than 1 and divisible only by 1 and itself.
 * Examples: 2, 3, 5, 7, 11, 13 ...
 *
 * Approach:
 * 1. Numbers <= 1 (0, 1, negatives) are never prime.
 * 2. Try dividing n by every number i from 2 up to sqrt(n).
 * 3. If any i divides n exactly (n % i == 0), n is NOT prime -> stop early.
 * 4. If no i divides n, n is prime.
 *
 * Why stop at sqrt(n)?
 * If n = a * b, then one of a or b must be <= sqrt(n).
 * Example: 36 = 4 * 9 -> 4 <= 6 (sqrt of 36), so we find 4 before reaching 6.
 *
 * Time Complexity:  O(sqrt(n))
 * Space Complexity: O(1)
 *
 * Execution Output:
 * Input: 7   -> 7 is a prime number
 * Input: 1   -> 1 is not a prime number
 * Input: 2   -> 2 is a prime number
 * Input: 12  -> 12 is not a prime number
 * Input: 29  -> 29 is a prime number
 * Input: 49  -> 49 is not a prime number
 * Input: 0   -> 0 is not a prime number
 * Input: -5  -> -5 is not a prime number
 */

import java.util.Scanner;

public class Checkingprimeornot {
    public static void main(String[] args) {
        // Read the number from the user
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n = sc.nextInt();
        sc.close();

        // Assume prime only if n > 1 (0, 1 and negatives are not prime)
        boolean isPrime = n > 1;

        // Check divisors from 2 up to sqrt(n)  (i * i <= n is the same as i <= sqrt(n))
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {      // i divides n exactly -> n has a divisor
                isPrime = false;   // so n is not prime
                break;             // no need to check further
            }
        }

        // Print the result
        if (isPrime) {
            System.out.println(n + " is a prime number");
        } else {
            System.out.println(n + " is not a prime number");
        }
    }
}
