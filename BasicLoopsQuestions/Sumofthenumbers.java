package loops.BasicLoopsQuestions;

/*
 * Sum of the Numbers
 * Reads a number n and prints the sum of all numbers from 1 to n.
 *
 * Input:
 * 10
 *
 * Output:
 * 55
 */

import java.util.Scanner;

public class Sumofthenumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;

        }
        System.out.println(sum);
        sc.close();
    }

}