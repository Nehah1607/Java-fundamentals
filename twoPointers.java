public class twoPointers 
{
    public static void ReverseArray(int[]a)
    {
        int leftIndex=0;
        int RightIndex=a.length-1;
        while(leftIndex<RightIndex)
        {
            int temp=a[leftIndex];
            a[leftIndex]=a[RightIndex];
            a[RightIndex]=temp;
            leftIndex++;
            RightIndex--;
        }
    }

    //check palindrome
    public static boolean isPalindrome(int[]a)
    {
        int leftIndex=0;
        int rightIndex=a.length-1;
        while(leftIndex<rightIndex)
        {
            if(a[leftIndex] != a[rightIndex])
            {
                return false;
            }
            leftIndex++;
            rightIndex--;
        }
        return true;
    }

    //check two arrays are equal
    public static void isArraysEqual(int[]a,int []b)
    {
          int leftIndex=0;
          int rightIndex=a.length-1;
          while(leftIndex<rightIndex)
          {
            
             leftIndex++;
             rightIndex--;
          }
    }
     public static void replaceDigitsInString(String a)
    {
        char[] c = a.toCharArray();
        for(int i = 0 ; i < a.length() ; i++)
        {
            char ch = a.charAt(i);
            if(ch >= '0' && ch <= '9' )
            {
                c[i] = '#';
            }
        }
        System.out.println(c);
    }
    public static void main(String[] args) 
    {
        int[] a={1,2,3,2,1};
        
        boolean result = isPalindrome(a);
        if(result )
        {
            System.out.println("palindrome");
        }
        else
        {
             System.out.println(" not palindrome");
        }

    }
}
