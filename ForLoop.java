public class ForLoop {
    public static void main(String args[])
    {
        int i=0;
        for(i=0;i<5;i++)
        {
            System.out.println("Hello world "+i);
        }

        // nested for loop
        for(i=0;i<5;i++)
        {
            System.out.println("fullday");
            int j=0;
            for(j=0;j<10-i;j++)
                {
                    System.out.println("hours"+j);
                }       
        }
    }
}
