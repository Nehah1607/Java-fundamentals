//pass different data types together using object
public class VarArgsObject 
{ 
    static  void show(Object...obj)
    {
     for(Object x:obj)
     {
        System.out.println(x);
     }
    }
    public static void main(String[] args) 
    {
        show(101,"Rahul", 92.5 ,true ,'A'); 
    }
}
