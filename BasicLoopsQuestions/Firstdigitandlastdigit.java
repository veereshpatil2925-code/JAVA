package loops.BasicLoopsQuestions;

import java.util.Scanner;

public class Firstdigitandlastdigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int last_digit = num % 10;
        int first_digit = num;
        while (first_digit >= 10) {
            first_digit /= 10;
        }
        System.out.println("FIRST DIGIT Is :- " + first_digit);
        System.out.println("LAST DIGIT IS :- " + last_digit);
        sc.close();
    }
}
