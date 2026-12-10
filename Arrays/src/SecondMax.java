/*
 * Prints the largest element, then the second largest.
 *
 * Output:
 * 23
 * 8
 */

public class SecondMax
{
    static void main(String[] args)
    {
        int[] arr = {1,2,3,4,23,6,7,8};
        int max = Integer.MIN_VALUE;
        int smax = Integer.MIN_VALUE;
        for(int i = 0; i< arr.length;i++)
        {
            if(arr[i]>max) max = arr[i];
        }
        for(int i = 0 ; i< arr.length;i++){
            if(arr[i]>smax && arr[i]!=max)
               smax = arr[i];
        }
        System.out.println(max);
        System.out.println(smax);
    }

}
