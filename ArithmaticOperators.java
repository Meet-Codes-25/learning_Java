import java.util.Scanner;
class ArithmaticOperators {
    public static void main(String args[])
    {
        Scanner obj = new Scanner(System.in);
        int a=0;
        int b=0;
        int result=0;

        
        System.out.println("Enter the value of a:: ");
        a=obj.nextInt();
        
        System.out.println("Enter the value of b:: ");
        b=obj.nextInt();

        // Additon operator
        result = a+b;
        System.out.println("Addition of a and b is :: "+result);
        
        // Subtraction operator
        result = a-b;
        System.out.println("Addition of a and b is :: "+result);
        
        // Multiplicaton operator
        result = a*b;
        System.out.println("Addition of a and b is :: "+result);
        
        // Division operator
        result = a/b;
        System.out.println("Addition of a and b is :: "+result);
        
        // Modulus operator
        result = a%b;
        System.out.println("Addition of a and b is :: "+result);

        // Post-increment (a++): Java uses the current value first, then increases a by 1.
        System.out.println("Value of a before Post increment: "+a);
        System.out.println("value of a using Post increment: "+a++);
        System.out.println("value of a after Post increment: "+a);

        // Pre-increment (++a): Java increases a by 1 first, then uses the new value.
        System.out.println("Value of a before pre increment: "+a);
        System.out.println("value of a using pre increment: "+ ++a);
        System.out.println("value of a after pre increment: "+a);

        // Post-decrement (a--): Java uses the current value first, then decreases a by 1.
        System.out.println("Value of a before Post decrement: "+a);
        System.out.println("value of a using Post decrement: "+a--);
        System.out.println("value of a after Post decrement: "+a);

        // Pre-decrement (--a): Java decreases a by 1 first, then uses the new value.
        System.out.println("Value of a before pre decrement: "+a);
        System.out.println("value of a using pre decrement: "+ --a);
        System.out.println("value of a after pre decrement: "+a);
        obj.close();

    }
    
}
