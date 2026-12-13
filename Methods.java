//static method
public class Methods 
{
    public static void greet()// no args no return method
    {
        System.out.println("Hello");
    }
    public  static void printSum(int x,int y) //Arguments , No return
    {
        int sum = x + y;
        System.out.println(sum);
    }
    public static int getNumber() // No args but returns
    {
       return 100;
    }
    public  static  int max(int a,int b)// args with return type
    {
       if(a>b)
        return a;
       else
        return b;
    }
    
  
    public static void main(String[] args) 
    {
        greet();
        printSum(10,20);
        int d = getNumber();
        int c = max(10,20);
        System.out.println(c);
        System.out.println(d);
    }
    
}
