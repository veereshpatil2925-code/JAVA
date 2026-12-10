package Methods_java;

/*
 * Prints a name, then a 6 x 6 square of stars using a method.
 *
 * Output:
 * Veeresh patil
 * * * * * * *
 * * * * * * *
 * * * * * * *
 * * * * * * *
 * * * * * * *
 * * * * * * *
 */

public class Simpleprograam
{
    public static void loop()
    {
        int n = 6;
        for(int row = 1;row<=n;row++)
        {
            for(int col = 1; col<=n;col++)
            {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void main(String[] args)
    {
        System.out.println("Veeresh patil");
        loop();
    }
}
