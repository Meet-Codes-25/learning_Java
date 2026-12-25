class TypeCasting
{
    public static void main(String args[])
    {
        int a = 10;
        double b = a; // Implicit casting from int to double
        System.out.println("Value of b: " + b);

         // 1. IMPLICIT TYPE CASTING (WIDENING)
        // Java automatically converts a compatible smaller
        // numeric type into a wider numeric type.
        // No manual casting is required.


        float c =5.55f;
        // int d = f ; wrong method
        int d = (int)c; // Explicit casting from float to int
        System.out.println("Value of d: " + d);

         // 2. EXPLICIT TYPE CASTING (NARROWING)
        // Used when converting a wider numeric type
        // into a narrower numeric type.
        // Manual casting is required.
        // Data or precision may be lost.

        
    }
}

