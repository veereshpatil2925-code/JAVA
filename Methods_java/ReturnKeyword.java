package Methods_java;

/*
 * Shows how return stops a method early (prints only when a >= 0).
 *
 * Output:
 * hello
 */

public class ReturnKeyword
{
    public static void greed(int a)
    {
        if (a < 0) return;
        System.out.println("hello");


    }
    static void main(String[] args)
    {
        greed(-0);
    }
}
