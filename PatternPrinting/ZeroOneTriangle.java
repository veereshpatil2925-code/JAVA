package PatternPrinting;

/*
 * 0-1 Triangle (Binary Triangle)
 * Prints 1 when (row + column) is even and 0 when it is odd,
 * so the 1s and 0s alternate.
 *
 * Input: n = 5
 *
 * Output:
 *   1
 *   0 1
 *   1 0 1
 *   0 1 0 1
 *   1 0 1 0 1
 */

import java.util.Scanner;

public class ZeroOneTriangle 
{
    public static void main(String[] args) 
    {
      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt();
      
      for(int row = 1 ; row<=n ; row++)
    {
        for(int col = 1 ; col<=row; col++)
        {
            int sum = row + col;
            if(sum % 2 == 0)
            {
                System.out.print(1+" ");
            
            }
            else
            {
                System.out.print(0+" ");
            }

        }
        System.out.println();

      }
      sc.close();
    }
    
}
