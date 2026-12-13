public class Recursion 
{
    public static void main(String[] args) 
    {
        int count =3;
        recursivePrint(count);
    //    int result = fibNumber(6);
    //    System.out.println(result);
    }
    // public static int fibNumber(int n)
    // {
    //     System.out.println("Value of n ="+n);
    //     if(n<=1)
    //         return n;

    //    int onePrev=fibNumber(n-1);
    //    int twoprev=fibNumber(n-2);
    //    int sum=onePrev+twoprev;
    //    System.out.println("prev="+onePrev+"Two prev="+twoprev +"="+sum);
    //    return sum;
    // }
    public static void recursivePrint(int count)
    {
        if (count==0)
        {
            return ;
        }
        System.out.println("Recursion count ="+count);
        recursivePrint(count-1);
        System.out.println("Recursion count ="+count);
        recursivePrint(count-1);

    }
}
