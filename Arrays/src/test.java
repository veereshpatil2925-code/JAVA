/*
 * Reads n numbers and prints the maximum.
 *
 * Input:
 * 5
 * 3 9 1 7 5
 *
 * Output:
 * 5
 * 3 9 1 7 5
 * 9
 */

import java.util.Scanner;

public class test
{
    static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        int max = Integer.MIN_VALUE;
        for(int i = 0;i< arr.length; i++)
        {
            arr[i] = sc.nextInt();
        }
        for(int i = 0 ; i<arr.length;i++)
        {
            if(arr[i]> max)
                max = arr[i];
        }
        System.out.println(max);

    }
}
