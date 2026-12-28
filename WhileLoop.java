public class WhileLoop 
{
    public static void main(String args[])
    {
        int i=0;
        //while loop
        while(i<=4)
        {
            System.out.println("Hi" +i);
            int j=1;
            while(j <= 2)
            {
                System.out.println("Hello!!");
                j++;
            }
            i++;
        }
        System.out.println("bye"+i);

        //do while
        int k=1;
        do{
            System.out.println("helloe..!!"+k);
            k++;
        }while(k<=5);

       }
}
