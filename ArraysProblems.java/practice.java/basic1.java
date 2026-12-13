public class basic1 
{
    void countZeros(int[]nums)
    {
        int count=0;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]==0)
            {
                count+=1;
            }
        }
       System.out.println("Count of zeros: "+count);
    }

    void getMaxNo(int[]nums)
    {
        int max=0;
        for(int i=0;i<nums.length;i++)
        {
            if (nums[i]>max)
            {
                max=nums[i];
            }
        }
        System.out.println("max value: "+max);
    }

    void getMinNo(int[]nums)
    {
        int min=nums[0];
        for(int i=0;i<nums.length;i++)
        {
            
            if(nums[i]<min)
            {
                min=nums[i];
            } 
        } 
        System.out.println("min value: "+min);
    }

    int CountNeg(int[]nums)
    {
        int count=0;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]<0)
            {
                count+=1;
            }
        }
        return  count;
    }

    public static void main(String[] args) 
    {
        int[]nums={-9,45,0,6,-2,67,90};
        basic1 obj=new basic1();
        obj.countZeros(nums);
        obj.getMaxNo(nums);
        obj.getMinNo(nums);
        obj.CountNeg(nums);
    }
}
