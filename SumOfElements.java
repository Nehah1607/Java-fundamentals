public class SumOfElements 
{
    void SumArray(int[]a)
    {   
        int sum=0;
        for (int i=0;i<a.length;i++)
        {
          sum+=a[i];
        }
        System.out.println("sum:"+sum);
    }
    public static void main(String[] args) 
    {   
        int[]a={5,10,20,50};
        SumOfElements obj = new SumOfElements();
        obj.SumArray(a);
    }
}
