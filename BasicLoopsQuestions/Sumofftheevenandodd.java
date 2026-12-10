package loops.BasicLoopsQuestions;

/*
 * Sum of Even and Odd Numbers
 * Reads a number n, prints the even numbers from 1 to n with their sum,
 * then the odd numbers from 1 to n with their sum.
 *
 * Input:
 * 10
 *
 * Output:
 * SUM OF THE EVEN NUMBERS
 * 2 4 6 8 10
 * the sum :- 30
 * SUM OF THE ODD NUMBERS
 * 1 3 5 7 9
 * the sum :- 25
 */

import java.util.Scanner;

public class Sumofftheevenandodd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int Sumeven = 0, Sumodd = 0;
        System.out.println("SUM OF THE EVEN NUMBERS");
        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0) {
                Sumeven += i;
                System.out.print(i + " ");
            }
        }
        System.out.println();
        System.out.println("the sum :- " + Sumeven);
        System.out.println("SUM OF THE ODD NUMBERS");
        for (int i = 1; i <= n; i++) {
            if (i % 2 != 0) {
                Sumodd += i;
                System.out.print(i + " ");
            }
        }
        System.out.println();
        System.out.println("the sum :- " + Sumodd);
        sc.close();

    }

}
