import java.util.Scanner;

public class Fib 
{
    public static void main(String[] args) 
    {   
        System.out.println("Enter the number: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a = 0;
        int b = 1;
        for (int i=1;i<=n;i++)
        {
            System.out.println(a+" ");
            int c = a+b;
            a=b;
            b=c;
        }
        sc.close();
    }
}
