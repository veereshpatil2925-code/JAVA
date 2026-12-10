package Methods_java;

/*
 * Permutations (nPr): reads n and r and prints n! / (n-r)!.
 *
 * Input:
 * 5 2
 *
 * Output:
 * 5 2
 * 20
 */

import java.util.Scanner;

public class Permutation
{
    public static int fact(int x)
    {
        int fact = 1;
        for (int i = 1; i <= x; i++)
        {
            fact *= i;
        }
        return fact;
    }


    static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int r = sc.nextInt();
        int npr = fact(n)/fact(n-r);
        System.out.println(npr);
    }
}
