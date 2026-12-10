package loops.BasicLoopsQuestions;

/*
 * Sum of Numbers
 * Reads a number n and prints the sum of all numbers from 1 to n.
 *
 * Input:
 * 10
 *
 * Output:
 * Sum = 55
 */

import java.util.Scanner;

public class SumOfNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum = sum + i;
        }
        System.out.println("Sum = " + sum);
        sc.close();
    }
}
