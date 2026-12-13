class InstanceMethods 
{ 
    public  void greet()// no args no return method
    {
        System.out.println("Hello");
    }
    public   void printSum(int x,int y) //Arguments , No return
    {
        int sum = x + y;
        System.out.println(sum);
    }
    public  int getNumber() // No args but returns
    {
       return 100;
    }
    public   int max(int a,int b)// args with return type
    {
       if(a>b)
        return a;
       else
        return b;
    }
    
  
    public static void main(String[] args) 
    {   //single  object for all the methods
        // InstanceMethods obj = new InstanceMethods();
        // int a=10;
        // int b=20;
        // obj.greet();
        // obj.printSum(a,b);
        // int d= obj.getNumber();
        // int c=obj.max(a,b);
        // System.out.println(c);
        // System.out.println(d);

        //one object for one method
        InstanceMethods obj1 = new InstanceMethods();
        obj1.greet();

        InstanceMethods obj2 = new InstanceMethods();
        obj2.printSum(10,20);

        InstanceMethods obj3 = new InstanceMethods();
        int d =obj3.getNumber();
        System.out.println(d);

        InstanceMethods obj4 = new InstanceMethods();
        int c=obj4.max(10,20);
        System.out.println(c);
    
    }
    
}

