
public class Errors {
     //String can not be resolved
     static int add() //instead of int ryt string
     { 
        //return "Hello"
        //fix 1
        return 100; //wrong return type
     }
    public static void main(String[] args) 
    {  
      //syntax error
      //Semantic error -->logical error -->compiled and ran
      //output is not same as excepted
      //gives who --> Jvm

       int a = 5;
       int b = 2;

       int area = 2*(a+b);// logic 
       System.out.println(area); 

       //wrong return type
       System.out.println(add());
    }

    
}