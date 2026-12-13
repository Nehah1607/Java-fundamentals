import java.util.Scanner;
//instance+return
public class EvenOddInst1 
{
   public int evenOddInst1(int number)
   {
    if (number%2==0)
    {
        return 0;
    }
    else
    {
        return 1;
    }
   }
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number");
        int number = sc.nextInt();

        EvenOddInst1  obj = new EvenOddInst1();
        int result = obj.evenOddInst1(number);
        if (result==0)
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
