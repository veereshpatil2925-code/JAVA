/*
 * Creates arrays in two ways and prints the first element.
 *
 * Output:
 * 12
 */

public class Array_basic
{
    static void main(String[] args)
    {
        int[] ar = {12,3,4,5,6,7};// now the index starts from 0-5
        // printing the values of array using indexing
        System.out.println(ar[0]);
        // Method 2 for array
        int[] arr = new int[5]; // the index of the array start froms 0-4
        arr[0] = 9;
        arr[2] = 8;
    }


}
