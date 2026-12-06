package PatternPrinting;

/*
 * Inverted Number Triangle
 * Each row prints numbers starting from 1; every row has one number less.
 *
 * Input: n = 5
 *
 * Output:
 *   1 2 3 4 5
 *   1 2 3 4
 *   1 2 3
 *   1 2
 *   1
 */

import java.util.Scanner;

public class InvertedNumberTriangle 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i = 1; i<=n ; i++)
        {
            for(int j = 1 ;j<=n-i+1;j++)
            {
                System.out.print(j+" ");

            }
            System.out.println();

        }
        sc.close();
    }
    
}
