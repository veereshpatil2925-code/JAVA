/*
 * Reads n numbers and prints only the even ones.
 *
 * Input:
 * 6
 * 1 2 3 4 5 6
 *
 * Output:
 * Enter the number of index :- 6
 * enter the number of elements in array:- 1 2 3 4 5 6
 * 2 4 6
 */

import java.util.Scanner;

public class even
{
    static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of index :- ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.print("enter the number of elements in array:- ");
        for (int i = 0; i < arr.length; i++)
        {
            arr[i] = sc.nextInt();
        }
        for (int i = 0; i < arr.length; i++)
        {
            if (arr[i] % 2 == 0)
                System.out.print(arr[i] + " ");
        }

    }
}


