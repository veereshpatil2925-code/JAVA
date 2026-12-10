/*
 * Reads n numbers and prints their sum.
 *
 * Input:
 * 5
 * 1 2 3 4 5
 *
 * Output:
 * Enter the number of index :-
 * 5
 * Enter the number of elements in array:-
 * 1 2 3 4 5
 * 15
 */

import java.util.Scanner;

public class Sumofarray
{
    static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        // taking in index as input
        int n , sum = 0;
        System.out.println("Enter the number of index :-");
        n = sc.nextInt();
        int [] arr = new int[n];
        // taking array elements as input
        System.out.println("Enter the number of elements in array:- ");
        for(int i = 0 ; i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
        // printing an array
        for(int i = 0 ; i<arr.length;i++){
            sum += arr[i];
        }
        System.out.println(sum);

    }
}
