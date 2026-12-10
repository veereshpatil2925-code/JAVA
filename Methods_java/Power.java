package Methods_java;

/*
 * Reads a and b and prints a to the power b.
 *
 * Input:
 * 2 5
 *
 * Output:
 * 2 5
 * 32
 */

import java.util.Scanner;
public class Power 
{
    public static void main(String[] args)
 {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int pow = 1;
        for(int i = 1 ; i<=b; i++){
            pow*=a;
        }
        System.out.println(pow);
        sc.close();

    }
}
