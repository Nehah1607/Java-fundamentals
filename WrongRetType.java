public class WrongRetType {
    public static void main(String[] args) 
    {  
    
        int age = 25;
        // int age = 30;   error -->duplicate local veriable

        //fix -->change variable name
        int Age=30;
        System.out.println(age);
        System.out.println(Age);

        //fix 2 -->update
        int age1 = 20;
        int age2 = 30;

        System.out.println(age1);
        System.out.println(age2);

        //type mismatch
        int x = 100;
        byte y =(byte)(x);
        System.out.println(y);
        
        //fix
        // int y1 = 3;
        
    }
    
}
