package loops.BasicLoopsQuestions;

/*
 * Sum of Digits
 * Reads a number n and prints the sum of its digits.
 *
 * Input:
 * 1234
 *
 * Output:
 * 10
 */

import java.util.Scanner;

public class Sumoofdigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        while (n != 0) {
            int digit = n % 10;
            sum += digit;
            n /= 10;
        }
        System.out.println(sum);
        sc.close();
    }

}
