import java.util.Scanner;

public class NestedElseIf {
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter age");
        int age = sc.nextInt();//string to int
        System.out.println("Enter percentage");
        int percentage = sc.nextInt();
        if(age>=18)
        {
            if (percentage>=90)
            {
                System.out.println("officer");
            }
            else if(percentage>=75)
            {
                System.out.println("Technical");
            }
            else if(percentage>=60)
            {
                System.out.println("GD");
            }
            else
            {
                System.out.println("Not qualified");
            }
        }
        else
        {
            System.out.println("Age not eligible");
        }
        sc.close();
    }
    
}
