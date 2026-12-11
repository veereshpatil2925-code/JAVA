package loops.BasicLoopsQuestions;

/*
 * Fibonacci Series
 * Reads a number n and prints the first n numbers of the Fibonacci series.
 *
 * Input:
 * 7
 *
 * Output:
 * Enter the number :- 
 * 0 1 1 2 3 5 8
 */

import java.util.Scanner;

public class Fabonaci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number :- ");
        int n = sc.nextInt();
        int firstnum = 0, secondnum = 1, thirdnum;
        for (int i = 1; i <= n; i++) {
            System.out.print(firstnum + " ");
            thirdnum = firstnum + secondnum;
            firstnum = secondnum;
            secondnum = thirdnum;
        }
        sc.close();
    }
}
