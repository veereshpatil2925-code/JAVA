/*
 * Finds the second largest element in an array.
 *
 * Output:
 * 8
 */

public class Printthesecondlargest
{
    static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8,9};
        int max = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        for(int i = 0;i< arr.length;i++)
        {
            if(arr[i] > max)
            {
                second = max;
                max = arr[i];
            }
            else if(arr[i] > second && arr[i] != max)
                second = arr[i];
        }
        System.out.println(second);
    }
}
