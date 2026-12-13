public class MethodsCallingMethods                                                                                                                                                                      
{
    public  static  void greet()
    {
        System.out.println("To algorithms");
    }
    public  static void welcome()
    {
        System.out.println("Welcome");
        greet();

        System.out.println("welcome method ends");
    }

    public static void main(String[] args) 
    {
        System.out.println("Main starts");
        welcome();
        System.out.println("Main ends");
    }
}
