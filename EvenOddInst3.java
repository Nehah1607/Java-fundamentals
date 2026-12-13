import java.util.Scanner;
//instance +boolean
public class EvenOddInst3
{
    public boolean evenOddInst(int number)
    {
        if (number%2==0)
        {
            return  true;
        }
        else{
            return false;
        }
    }

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number");
        int number = sc.nextInt();
        EvenOddInst3 obj = new EvenOddInst3();
        boolean result = obj.evenOddInst(number);
        if (result)
        {
            System.out.println("even");
        }
        else
            {
            System.out.println("odd");
        }
        sc.close();

    }
}
