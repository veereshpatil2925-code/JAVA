package PatternPrinting;

/*
 * Butterfly Pattern
 * Two star triangles facing each other, with the gap in the middle shrinking
 * as the rows go down, then growing again (like butterfly wings).
 *
 * n = 5
 *
 * Output:
 *   *                 *
 *   * *             * *
 *   * * *         * * *
 *   * * * *     * * * *
 *   * * * * * * * * * *
 *   * * * * * * * * * *
 *   * * * *     * * * *
 *   * * *         * * *
 *   * *             * *
 *   *                 *
 */

public class ButterflyPattern 
{
    public static void main(String[] args) 
    {
        int n = 5;
    // upper part 
    for(int i = 1 ; i<=n ;i++)
    {
        // for stars
        for(int j = 1 ; j<=i ;j++)
        {
            System.out.print("* ");
        }
        int spaces = 4 * (n-i);
        for(int j = 1 ; j<=spaces; j++)
        {
            System.out.print(" ");
        }
        for(int j = 1 ; j<=i ; j++) 
        {
            System.out.print("* ");

        }
        System.out.println();
    }
    for(int i = n ; i>=1 ;i--)
    {
        // for stars
        for(int j = 1 ; j<=i ;j++)
        {
            System.out.print("* ");
        }
        int spaces = 4 * (n-i);
        for(int j = 1 ; j<=spaces; j++)
        {
            System.out.print(" ");
        }
        for(int j = 1 ; j<=i ; j++) 
        {
            System.out.print("* ");

        }
        System.out.println();
    }
        
    }
    
}
