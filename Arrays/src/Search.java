/*
 * Linear search: reads n numbers and a target, then prints where the target is.
 *
 * Input:
 * 5
 * 10 20 30 40 50
 * 30
 *
 * Output:
 * Enter size of array: 5
 * Enter 5 elements:
 * 10 20 30 40 50
 * Enter element to search: 30
 * 30 found at index 2
 */

import java.util.Scanner;

public class Search {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter element to search: ");
        int target = sc.nextInt();

        boolean found = false;
        for (int i = 0; i < n; i++)
        {
            if (arr[i] == target)
            {
                System.out.println(target + " found at index " + i);
                found = true;
            }
        }

        if (!found) {
            System.out.println(target + " not found in the array");
        }

        sc.close();
    }
}