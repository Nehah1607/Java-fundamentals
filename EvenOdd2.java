import java.util.Scanner;
//static + return
public class EvenOdd2 
{
    public  static int evenodd(int number)
    {
        if (number%2==0)
        {
            return  0;

        }
        else
        {
            return 1;
        }
    }

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        int number= sc.nextInt();
        int result = evenodd(number);
        //int result =0;

        //new
        if (result ==0)
        {
            System.out.println("Even");
        }
        else
        {
            System.out.println("Odd");
        }
        sc.close();
    }
}
