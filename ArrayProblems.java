import java.util.Scanner;
public class ArrayProblems 
{
    public static int getSumOfNumberEndindWithDigit(int[]nums,int digit)
    {
     if(nums==null || nums.length==0)
     {
        return 0;
     }
     int sum=0;
     int LastDigit=0;

     for(int i=0;i<nums.length;i++)
     {
        LastDigit=nums[i]%10;
        if(LastDigit==digit)
        {
            sum+=nums[i];
        }
     }
     return sum;
    }
   
    public static void main(String[] args) 
    {
        int []nums={23,45,44,4,67};
        //int []nums={0,0,0,0};
        //int []nums={2,2,2,2};
        //int []nums={-2,-6,-43,-90};
        //int []nums=null;
        //int []nums={23,56,34,12,1};
        //int []nums={2};

        System.out.println("Enter the digit from(0-9):");
        Scanner sc = new Scanner(System.in);
        int digit = sc.nextInt();
        ArrayProblems obj = new ArrayProblems();
        int result = obj.getSumOfNumberEndindWithDigit(nums,digit);
        System.out.println(result);
        sc.close();
    }
}
