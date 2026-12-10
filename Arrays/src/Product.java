/*
 * Reads n numbers and prints their product.
 *
 * Input:
 * 4
 * 1 2 3 4
 *
 * Output:
 * Enter the number of index :-
 * 4
 * Enter the number of elements in array:-
 * 1 2 3 4
 * 24
 */

import java.util.Scanner;

public class Product
{
    static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        // taking in index as input
        int n , pro = 1;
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
            pro*=arr[i];
        }
        System.out.println(pro);

    }
}
