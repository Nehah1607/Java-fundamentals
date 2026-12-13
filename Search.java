public class Search 
{
    void LinearSearch(int[]nums,int key)
    {
        for(int i=0;i<nums.length;i++)
        {
            if (key==nums[i])
            {
                return  ;
                
            }
        }
    }
    public static void main(String[] args) 
    {
        int[]nums={90,34,56,77,4};
        int  key=34;
        Search  obj =new Search();
        obj.LinearSearch(nums, key);

    }
}
