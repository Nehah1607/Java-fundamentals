public class Operators {
    public static void main(String[] args) 
    {  
        // In java relation operator returns true or false only(boolean)
        System.out.println("Relational Operatots");
        int e =20;
        int f =10;
        System.out.println(e>f);
        System.out.println(e<f);
        System.out.println(e>=f);
        System.out.println(e<=f);
        System.out.println(e==f);
        System.out.println(e!=f);

        //Logical operator
        System.out.println("Logical operator");
        boolean x = true;
        boolean y = false;
        
        System.out.println(x && y);
        System.out.println(x || y);
        System.out.println(!x);
        System.out.println(!y);

        //compound operator
        System.out.println("Compound Operator");
        int h = 10;
        h+=5;
        System.out.println(h);

        h-=3;
        System.out.println(h);

        h*=2;
        System.out.println(h);

        h/=6;
        System.out.println(h);

        h%=3;
        System.out.println(h);

        //Ternary operator
        System.out.println("Ternary Operator");

        int i =30;
        int j = 40;

        //syntax-->datatype variable_name = (conditional check)?true: false;
        int max = (i>j)?i:j;
        System.out.println(max);


    }
    
}
