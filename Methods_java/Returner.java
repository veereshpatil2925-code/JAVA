package Methods_java;

/*
 * Reads a number and prints true if it is even, false if it is odd.
 *
 * Input:
 * 4
 *
 * Output:
 * 4
 * true
 */

import java.util.Scanner;

public class Returner
{
    public static boolean Iseven(int x)
    {
        if(x%2!=0)
        {
            return false;
        }
        return true;
    }
    static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        System.out.println((Iseven(x)));

    }
}
