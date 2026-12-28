import java.util.Scanner;
public class TernaryOperator 
{
    public static void main(String args[])
{
    Scanner obj = new Scanner(System.in);
    int n = 0;
    int value=0;
    int result = 0;
    System.out.println("Enter the value of n:: ");
    n=obj.nextInt();
    // System.exit(0);
    result = (n>=5) ? (value = 15) : (value = 10);
    System.out.println(value);
    System.out.println(result);
// TERNARY OPERATOR (? :)

// The ternary operator is a short way to write if-else.
// It checks a condition and chooses one of two values.

// Syntax:
// variable = (condition) ? valueIfTrue : valueIfFalse;

// If the condition is true, the first value is selected.
// If the condition is false, the second value is selected.

    obj.close();

}
    
}
