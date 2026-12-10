// Write a method to calculate the factorial of a number.
package Methods_java;

/*
 * Reads a number and prints its factorial using a method.
 *
 * Input:
 * 5
 *
 * Output:
 * 5
 * the factorial of the number is :- 120
 */

import java.util.Scanner;

public class Factorail
{
    public static int fact(int x)
    {
        int fact = 1;
        for(int i = 1 ; i<=x;i++)
        {
            fact*=i;
        }
        return fact;
    }

    static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        System.out.println("the factorial of the number is :- "+fact(x));
    }
}
