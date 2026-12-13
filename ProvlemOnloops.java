import java.util.Scanner;

class ProvlemOnloops
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number :");
        // int number = sc.nextInt();
        int sum=0;//empty hand

        for(int i=1;i<=5;i++)
        {
            sum=sum+i;
        }
         System.out.println("sum" +sum);
        sc.close();
    }
}
