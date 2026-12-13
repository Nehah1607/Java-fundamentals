import java.util.Scanner;

public class CombineCondition {
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Age");
        int age =sc.nextInt();
        System.out.println("enter height");
        int height=sc.nextInt();
        System.out.println("percentage :");
        double percentage = sc.nextDouble();
        System.out.println("Are you medically fit?");
        boolean medicalFit =sc.nextBoolean();
        System.out.println("\n===========AND(&&)============");
        
        //All condition must be true
        if(age>=18 && height>=170 && medicalFit)
        {
            System.out.println("Eligible for Army");
        }
        else
        {
            System.out.println("Not eligible for Army");
        }
        System.out.println("\n==============OR(||)===========");
        System.out.println("|| ---> atleast one condition must be true");
        if(percentage>=90 || medicalFit)
        {
            System.out.println("Special Consideration");
        }
        else
        {
            System.out.println("No special consideration");
        }
        //reverse boolean
        System.out.println("Reverse boolean");
        if(medicalFit)
        {
            System.out.println("Medical test failed");
        }
        else
        {
            System.out.println("passed");
        }

        //combine all operators
        System.out.println("Combine all operator");
        if((age>=18 && height>=170)  &&  (percentage>=60 ||medicalFit))
        {
            System.out.println("Final selection eligible");
        }
        else
        {
            System.out.println("Rejected");
        }
        sc.close();
    }
}
