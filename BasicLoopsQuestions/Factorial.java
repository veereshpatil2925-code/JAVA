package loops.BasicLoopsQuestions;

/*
 * Factorial
 * Reads a number n and prints its factorial (n! = 1 x 2 x ... x n).
 *
 * Input:
 * 5
 *
 * Output:
 * 120
 */

import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        System.out.println(fact);
        sc.close();
    }

}
