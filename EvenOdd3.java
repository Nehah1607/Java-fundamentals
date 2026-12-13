import java.util.Scanner;

public class EvenOdd3
//static + boolean
{  public  static boolean isEven(int number)
    {
        if (number%2==0)
        {
            return true;
        }
        else
        {
           return  false;
        }
    }
    public static void main(String[] args) 
    {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter number");
        int number = sc.nextInt();
        boolean result =isEven(number);

        //printing

        if (result)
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
