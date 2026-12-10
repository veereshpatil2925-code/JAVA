/*
 * Reads n numbers and prints their sum and average.
 *
 * Input:
 * 5
 * 10 20 30 40 50
 *
 * Output:
 * Enter the number of index :- 5
 * enter the number of elements in array:- 10 20 30 40 50
 * The sum of the array is :- 150
 * The Average of the array is :-30.0
 */

import java.util.Scanner;

public class sumandaverage
{
    static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of index :- ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        int sum = 0;
        double Average = 0;
        System.out.print("enter the number of elements in array:- ");
        for (int i = 0; i < arr.length; i++)
        {
            arr[i] = sc.nextInt();
        }
        for (int i = 0; i < arr.length; i++)
        {
            sum += arr[i];
        }
        Average = (double) sum / arr.length;
        System.out.println("The sum of the array is :- " + sum);
        System.out.print("The Average of the array is :-"+Average);
    }
}
