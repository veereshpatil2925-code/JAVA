package PatternPrinting;

/*
 * Right-Aligned Star Triangle
 * A star triangle pushed to the right side: row i has i stars.
 *
 * Input: n = 5
 *
 * Output:
 *             *
 *           * *
 *         * * *
 *       * * * *
 *     * * * * *
 */

import java.util.Scanner;

public class RightAlignedTriangle 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // outer loops for rows
        for(int i = 1 ; i<=n;i++)
        {
            for(int j = 1 ; j<=n-i+1;j++)
            {
                System.out.print("  ");

            }
            for(int j = 1 ; j<=i;j++)
            {
                System.out.print("* ");

            }
            System.out.println();

        }
        sc.close();

    }
    
}
