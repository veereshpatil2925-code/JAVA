package PatternPrinting;

/*
 * Hollow Diamond
 * A diamond made of stars where only the outline is printed and the inside is empty.
 * Top half grows wider, bottom half shrinks (middle row printed once).
 *
 * n = 5
 *
 * Output:
 *       *
 *      * *
 *     *   *
 *    *     *
 *   *       *
 *    *     *
 *     *   *
 *      * *
 *       *
 */

public class HollowDiamond
{
    public static void main(String[] args)
    {
        int n = 5;

        // Top half
        for(int i = 1 ; i<=n ; i++)
        {
            for(int j = 1 ; j<=n-i; j++)
            {
                System.out.print(" ");
            }
            for(int j = 1 ; j<=2*i-1;j++)
            {
                if(j == 1 || j == 2*i-1)
                {
                    System.out.print("*");
                }
                else
                {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

        // Bottom half (starts from n-1 so the middle row is not printed twice)
        for(int i = n-1 ; i>=1 ; i--)
        {
            for(int j = 1 ; j<=n-i; j++)
            {
                System.out.print(" ");
            }
            for(int j = 1 ; j<=2*i-1;j++)
            {
                if(j == 1 || j == 2*i-1)
                {
                    System.out.print("*");
                }
                else
                {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}