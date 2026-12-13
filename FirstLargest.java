public class FirstLargest {
    int FirstMax(int[]a)
    {  
       int max = a[0];
       for(int i=1;i<a.length;i++)
       {
        if (a[i]>max)
        {
            max=a[i];
        }
       }
       return max;
    }
    public static void main(String[] args) 
    {
        int []a={0,-1,-6,-5,-4}; // {-1,-5,-6,-7,-8} {9,7,6,5,2,3,1} {0,0,0,0,0} {1,2,2,3,3,4}   
        FirstLargest obj = new FirstLargest();
        int result=obj.FirstMax(a);
        System.out.println(result);
    }
    
}
