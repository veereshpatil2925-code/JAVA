/*
 * Prints the product of all elements (1 x 2 x ... x 9).
 *
 * Output:
 * 362880
 */

public class productarray
{
    static void main() {
      int[] arr = {1,2,3,4,5,6,7,8,9};
      int product = 1;
        for(int i = 0 ; i< arr.length;i++){
            product*=arr[i];
        }
        System.out.println(product);
    }
}
