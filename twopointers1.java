public class twopointers1 
{
    // public static void ReverseArray(int []arr)
    // {
    //     int leftIndex=0;
    //     int temp=0;
    //     int RightIndex= arr.length-1;
    //     while(leftIndex<RightIndex)
    //     {
    //        temp=arr[leftIndex];
    //        arr[leftIndex]=arr[RightIndex];
    //        arr[RightIndex]=temp;
    //        leftIndex++;
    //        RightIndex--;
    //     }
    // }
    // public static boolean isPalindrome(int []arr)
    // {
    //     int leftIndex=0;
    //     int RightIndex=arr.length-1;
    //     while(leftIndex<RightIndex)
    //     {
    //         if (arr[leftIndex]==arr[RightIndex])
    //         {
    //             leftIndex++;
    //             RightIndex--;  
    //         }
    //         else
    //         {
    //             return false;
    //         }
           
    //     }
    //      return true;
    // }

    // public static void PrintArrayEndsToMid(int[]arr)
    // {
    //     int leftIndex=0;
    //     int rightIndex=arr.length-1;
    //     while(leftIndex<=rightIndex)
    //     {
    //         if(leftIndex==rightIndex)
    //         {
    //             System.out.println(arr[leftIndex]);
    //             break;
    //         }
    //         else
    //         {
    //         System.out.println(arr[leftIndex]+ " --> "+arr[rightIndex]);
    //         leftIndex++;
    //         rightIndex--;
    //         }
    //     }
    // }
    // public  static boolean isArrayEqual(int[]arr,int []arr1)
    // {
    //     int FirstArrayleftIndex=0;
    //     int SecondArrayleftIndex=0;
    //     while(FirstArrayleftIndex < arr.length && SecondArrayleftIndex<arr1.length)
    //     {
    //         if(arr[FirstArrayleftIndex]!=arr1[SecondArrayleftIndex])
    //         {
    //             return false;
    //         }
    //         FirstArrayleftIndex++;
    //         SecondArrayleftIndex++;
    //     }
    //     return true;
    // }
    // public  static void sumOFOppositeElements(int[]arr)
    // {
    //     int leftindex=0;
    //     int rightIndex=arr.length-1;
    //     while(leftindex<rightIndex)
    //     {
    //     int sum=arr[leftindex]+arr[rightIndex];
    //     System.out.println(arr[leftindex]+" + "+arr[rightIndex] +" = " +sum);
    //     leftindex++;
    //     rightIndex--;
    //     }
    // }

    public static void moveZeros(int[]arr)
    {
        int leftIndex=0;
        int rightIndex=arr.length-1;
        while(leftIndex<rightIndex )
        {
            if(arr[leftIndex]==0  && arr[rightIndex] != 0)
            {
                int temp=arr[leftIndex];
                arr[leftIndex]=arr[rightIndex];
                arr[rightIndex]=temp;
                leftIndex++;
                rightIndex--;
            }
            else if(arr[leftIndex]!=0)
            {
                leftIndex++;
            }
            else
            {
                rightIndex--;
            }
        }
        for(int x:arr)
        {
             System.out.print(x+" ");
        }
    
    }
    public static void main(String[] args) 
    {
        int []arr={1,0,3,0,5,6};
   
        // ReverseArray(arr);
        // isPalindrome(arr);
        //  for(int i=0;i<arr.length;i++)
        // {
        //     System.out.print(arr[i]+" ");
        // }
        // if(isPalindrome(arr))
        // {
        //     System.out.println("Its Palindrome number");
        // }
        // else
        // {
        //      System.out.println("Its not Palindrome number");
        // }

        //  boolean res= isArrayEqual(arr,arr1);
        //  if (res)
        //  {
        //     System.out.println("equal");
        //  }
        //  else
        //  {
        //     System.out.println("Not equal");
        //  }
          
        // PrintArrayEndsToMid(arr);
        // sumOFOppositeElements(arr);
        moveZeros(arr);
        
    
    }
}
