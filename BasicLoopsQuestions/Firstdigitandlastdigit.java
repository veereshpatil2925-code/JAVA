/*
 * Program: Find the first and last digit of a number.
 *
 * Sample Input:
 * 12345
 *
 * Output:
 * FIRST DIGIT Is :- 1
 * LAST DIGIT IS :- 5
 */
package loops.BasicLoopsQuestions;

import java.util.Scanner;

public class Firstdigitandlastdigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        // Last digit = remainder when divided by 10
        int last_digit = num % 10;

        // First digit: keep removing the last digit until one digit is left
        int first_digit = num;
        while (first_digit >= 10) {
            first_digit /= 10;
        }

        System.out.println("FIRST DIGIT Is :- " + first_digit);
        System.out.println("LAST DIGIT IS :- " + last_digit);
        sc.close();
    }
}
