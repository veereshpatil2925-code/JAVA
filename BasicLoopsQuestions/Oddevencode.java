package loops.BasicLoopsQuestions;

/*
 * Odd and Even Numbers
 * Reads a number n and prints all even numbers, then all odd numbers, from 1 to n.
 *
 * Input:
 * 10
 *
 * Output:
 * Even numbers
 * 2 4 6 8 10
 * odd numbers
 * 1 3 5 7 9
 */

import java.util.Scanner;

public class Oddevencode {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("Even numbers");
        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0) {
                System.out.print(i + " ");

            }
        }
        System.out.println();
        System.out.println("odd numbers ");
        for (int i = 1; i <= n; i++) {
            if (i % 2 != 0) {
                System.out.print(i + " ");

            }
        }
        sc.close();
    }
}