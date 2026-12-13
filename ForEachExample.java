public class ForEachExample
{
    public void printArray(int[]a)
    {   
        int sum=0;
        for(int x:a)
        {
        
         sum+=x;
        }
        System.out.println(sum);
    }
    public void maxArray(int[]a)
    {
        int max=0;
        for(int x:a)
        {
            if (x>max)
            {
             max=x;
            }
        }
        System.out.println("max:"+max);
    }
    public void minArray(int[]a)
    {
        int min = a[0];
        for(int x:a)
        {
         if (x<min)
         {
            min=x;
         }
        }
        System.out.println("min:"+min);
    }
   
    public static void main(String[] args) 
    {
        int[]a = {10,20,100,30};
        ForEachExample obj = new ForEachExample();
        // obj.printArray(a);
        obj.maxArray(a);
        obj.minArray(a);

    }
}
