package loops.BasicLoopsQuestions;

/*
 Execution Output:
 Input: 100
 2 3 5 7 11 13 17 19 23 29 31 37 41 43 47 53 59 61 67 71 73 79 83 89 97
 Total primes: 25

 Input: 10
 2 3 5 7
 Total primes: 4

 Input: 1
 (no primes printed)
 Total primes: 0
*/

import java.util.Scanner;

public class PrimeNumbersFrom1To100 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); // upper limit, e.g. 100
        int count = 0;
        for (int num = 2; num <= n; num++) { // check every number from 2 to n
            boolean use = true; // reset for each number
            for (int i = 2; i * i <= num; i++) {
                if (num % i == 0) {
                    use = false; // found a divisor, so not prime
                    break;
                }
            }
            if (use) {
                System.out.print(num + " ");
                count++;
            }
        }
        System.out.println();
        System.out.println("Total primes: " + count);
        sc.close();
    }

}
