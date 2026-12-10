package Methods_java;

/*
 * Calls a method with a name and an age to print an introduction.
 *
 * Output:
 * HELLO MY NAME IS VEERESH MY AGE IS 21
 * HELLO MY NAME IS ABCD MY AGE IS 78
 */

public class Intro
{
    public static void intro(String name, int age)
    {
        System.out.println("HELLO MY NAME IS " + name+" MY AGE IS "+ age);
    }

    static void main(String[] args)
    {
       intro("VEERESH",21);
       intro("ABCD",78);
    }

}
