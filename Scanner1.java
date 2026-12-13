import java.util.*;
class Scanner1 
{ 
    public static void main(String[] args) 
    {
        
        Scanner sc = new Scanner(System.in); //sc -->[]
        int a ,b ,c ; // place create madbeku to store value
        System.out.println("Enter first number: ");
        a =sc.nextInt(); 
        System.out.println("Enter second number: ");
        b =sc.nextInt();
         
        c = a+b;
        System.out.println("sum: "+c);
        sc.close();
    }
}  

