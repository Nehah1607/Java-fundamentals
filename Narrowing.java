public class Narrowing 
{
    public static void main(String[] args)
    {
        double d = 123.75;

        int i = (int)(d); // type casting -->Narrowing
        short s = (short)(i);
        byte b = (byte)(d);

        System.out.println(d);
        System.out.println(i);
        System.out.println(s);
        System.out.println(b);
        
        // int i = 130;
        // byte b =(byte)(i);
        // System.out.println(i);
        // System.out.println(b);

        
    }
}
