public class ClassAndObject 
{
    int Value()
    {
        int a=15;
        System.out.println("Value of a is :"+a);
        return 0;
    }
    public static void main(String args[])
    {

        ClassAndObject obj1 = new ClassAndObject();
        int result=obj1.Value();

        // obj1.close();
    }
}
