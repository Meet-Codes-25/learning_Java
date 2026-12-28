import java.util.Scanner;
public class Switch {
    public static void main(String args[])
    {
        Scanner obj = new Scanner(System.in);
        // int day=0;
        // System.out.println("Enter the day number:: ");
        // day=obj.nextInt();
        int num=0;
        
        while(num!=8)
        {
        System.out.println("Choose the number (1,2,3,4,5,6,7) to see days and press 8 to exit");
        num=obj.nextInt();
        if(num!=8){
        switch(num)
        {
            case 1:
            System.out.println("Monday");
            break;

            case 2:
            System.out.println("Tuesday");
            break;

            case 3:
            System.out.println("Wednesday");
            break;

            case 4:
            System.out.println("Thursday");
            break;

            case 5:
            System.out.println("Friday");
            break;

            case 6:
            System.out.println("Saturday");
            break;

            case 7:
            System.out.println("Sunday");
            break;

            default:
            System.out.println("Invalid number");
            break;

        }
    }
    else
    {
        System.out.println("Thank you and get lost");
    }
    }
    obj.close();

}
}
