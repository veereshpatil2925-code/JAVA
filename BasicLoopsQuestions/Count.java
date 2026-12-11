package loops.BasicLoopsQuestions;

/*
 * Count Digits
 * Reads a number n and prints how many digits it has.
 *
 * Input:
 * 12345
 *
 * Output:
 * Enter the number to count the digit :- 
 * The the total number of digit is :- 5
 */

import java.util.Scanner;

public class Count {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number to count the digit :- ");
        int n = sc.nextInt();
        int count = 0;
        while (n != 0) {
            count++;
            n /= 10;
        }
        System.out.println("The the total number of digit is :- " + count);
        sc.close();
    }

}
