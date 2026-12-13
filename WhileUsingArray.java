class WhileUsingArray
{
    // void printArray(int[]a)
    // {   
    //     int i=0;
    //     while( i<a.length)
    //     {
    //      System.out.println(a[i]);
    //      i++;
    //     }
    // }

    void modify(int[]a)
    {   
        int [] copy=a;
        a[2] = 100;
        int i=0;
        while(i<a.length)
        {
            System.out.println(a[i]);
            i++;
        }
        System.out.println();
        for( i=0;i<copy.length;i++)
        {
            System.out.println(copy[i]);
        }

    }
    public static void main(String[] args)
    {
       WhileUsingArray obj = new WhileUsingArray();
       int[]a ={20,30,40,50,60};
    //    obj.printArray(a);
    obj.modify(a);
       
    }
}