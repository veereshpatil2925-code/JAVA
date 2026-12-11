package loops.BasicLoopsQuestions;

import java.util.Scanner;

public class Reverese {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int rev = 0;
        while (n != 0) {
            int digit = n % 10;
            rev = rev * 10 + digit;
            n /= 10;
        }
        System.out.println(rev);
        sc.close();
    }

}

/*
 * Execution Output:
 *
 * Input: 1234 -> Output: 4321
 * Input: 1200 -> Output: 21 (trailing zeros are dropped)
 * Input: -567 -> Output: -765
 * Input: 7 -> Output: 7
 */
