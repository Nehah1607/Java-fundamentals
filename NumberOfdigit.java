import java.util.Scanner;

public class NumberOfdigit 
{
    public int NumberOfdigits(int number)
    {
        int count =0;
        while(number>0)
        {
            count++;
            number = number/10;
        }
        return count;
    }
    public static void main(String[] args) 
    {
        System.out.println("Enter a number");
    
        Scanner sc =new Scanner(System.in);
        int number = sc.nextInt();
        NumberOfdigit obj =new NumberOfdigit();
        
        int result  = obj.NumberOfdigits(number);
        System.out.println("Number of digits: "+result);
        sc.close();
         }
 }

