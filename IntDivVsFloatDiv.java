public class IntDivVsFloatDiv 
{
    public static void main(String[] args) 
    {
        int a = 7;
        int b = 2;
         
        //integer division
        System.err.println("Integer Division:"+(a/b)); 
        
        //Float point division
        float x = 7;
        float y = 2;

        System.out.println("Floating Divi:"+(x/y));// 7/2 = 3

        double p = 7;
        double q = 2;

        System.err.println("double Div:"+(p/q));//3.5

        // type cast and divide
        System.err.println("float div int :"+((float)(a)/b)); //3.5
        System.err.println("float div int :"+((double)(a)/b)); //3.5
        System.err.println("float div int :"+(a/(double)b)); //3.5

        //some more combination

        System.out.println(7/2);
        System.out.println(7.0/2);
        System.out.println(7/2.0);
        System.out.println(7.0/2.0);

    }
}
