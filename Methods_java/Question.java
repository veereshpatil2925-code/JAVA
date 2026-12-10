package Methods_java;

/*
 * Prints student information passed to a method.
 *
 * Output:
 * FUll NAME:- VEERESH PATIL
 * AGE :- 21
 * CLASS :- 4
 * GRADE :- 90
 */

public class Question
{
    public static void information(String name,int age,int Class,int grade)
    {
        System.out.println("FUll NAME:- "+ name);
        System.out.println("AGE :- "+ age);
        System.out.println("CLASS :- "+ Class);
        System.out.println("GRADE :- "+ grade);
    }

    static void main(String[] args)
    {
        information("VEERESH PATIL",21,4,90);
    }
}
