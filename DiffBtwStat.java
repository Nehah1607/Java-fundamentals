//How JVM behave with static,instance and local variable
public class DiffBtwStat {
    static int b;
    int c;
    public static void main(String[]args)
    {
     //It is mandatory that assign a value
     //int a;
     //System.out.println(a);

    //static demo
    System.out.println(b);
    //instance
    DiffBtwStat obj = new DiffBtwStat();
    System.out.println(obj.c);
    }  
}
