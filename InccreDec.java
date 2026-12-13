public class InccreDec {
    public static void main(String[] args) 
    {
        //===== Section 1 =======
        System.out.println("Section :post Increment and pre Increment");
        int a=10;
        System.out.println(a++);// 10
        System.out.println(a); // 11

        System.out.println(a++);//11
        System.out.println(a);//12

        System.out.println(++a);//13
        System.out.println(a); // 13
        

        System.out.println(a++);//13
        System.out.println(a);//14  


        System.out.println("Section - 2: post Decement and pre decrement");
        int b = 14;
        System.out.println(b--);//14
        System.out.println(b);//13

        System.out.println(--b);//12
        System.out.println(b);//12
         
        System.out.println(b--);//12
        System.out.println(b);//11

        System.out.println(b--);//11
        System.out.println(b);//10
         

        System.out.println("Section -3: Assignment with post Increment");
        int c = 10;
        int d = c++;
        System.out.println(d);//10
        System.out.println(c);//11

        System.out.println("Section -4 :Assignment with pre Increment");
        int e=10;
        int f=++e;

        System.out.println(e);//11
        System.out.println(f);//11

        // homework --take input , assignment withnDecment and post
         
        System.out.println("Section --5: simple expression");
        int g = 10;
        System.out.println(g++ + 5); //15
        System.out.println(g);//11


        System.out.println(++g +5);//17
        System.out.println(g);//12
        

        System.out.println("Section 6:complex expression");
        int h =10;
        System.out.println(h++ + ++h);
        System.out.println(h++ - ++h);

        System.out.println(++h - ++h);
        System.out.println(++h - h++);
        System.out.println(++h - ++h);
        System.out.println(++h - h++);
        System.out.println(h);
        System.out.println(++h - (--h));
        System.out.println(h);
        
        //homework -- mix the expression
        System.out.println("Homework: Mix Expression");

       int x = 10;

       System.out.println(x++ + --x);       // 20
       System.out.println(++x - x--);      // 0
       System.out.println(x-- + ++x);      // 20
       System.out.println(--x - x++);      // 0
       System.out.println(++x + x++ - --x); // 11
       System.out.println(x++ - --x + ++x); // 12
       System.out.println(--x + x-- - ++x); // 11
       System.out.println(x);               // 11


        System.out.println("Section 7 : char Increment");
        char ch1='A';
        System.out.println(ch1++);//A
        System.out.println(ch1);//B

        System.out.println(++ch1);//C
        System.out.println(ch1);//C
  
        //homework char decrement
        System.out.println("Section 8 : char Decrement");

        char ch2 = 'D';

        System.out.println(ch2--);  // D
        System.out.println(ch2);    // C

        System.out.println(--ch2);  // B
        System.out.println(ch2);    // B

        //homework --char and ASCII/unicode
        char ch22 ='9';//unicode -- 57

        System.out.println(++ch22);//58
        System.out.println(ch22);//58

        // System.out.println("Section - 9: Boolean");
        // boolean flag = true;
        
        System.out.println("section -10: Literals--Fixed values cannot be compiled,we get error");
        System.out.println("++ and -- can be applied to variable only not literals");
    }
}
