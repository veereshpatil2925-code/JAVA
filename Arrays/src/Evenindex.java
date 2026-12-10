/*
 * Doubles the elements at even indexes and adds 10 to the elements at odd indexes.
 *
 * Output:
 * 2 12 6 14 12 17 16 19
 */

public class Evenindex
{
    static void main()
    {
        int[] arr = {1,2,3,4,6,7,8,9};
//        int even = 2;
//        int odd = 10;
        for(int i = 0 ; i< arr.length;i++)
        {
            if (i % 2 == 0)
            {
                System.out.print(arr[i]*2+" ");
            }
            else System.out.print(arr[i]+10+" ");

        }
    }
}
