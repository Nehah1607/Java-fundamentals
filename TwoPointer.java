class TwoPointer
{
    //=========================================================
    // Method : Outside to Inside Traversal (Two Pointer)
    // Purpose : Traverse the array from both ends towards
    //           the center.
    //=========================================================
    void printOutsideToInside(int[] nums)
    {   
        System.out.println("Print From Ends And Move Towards Centre");
        int left = 0;
        int right = nums.length - 1;

        while(left <= right)
        {
            // If both pointers are on the same element
            if(left == right)
            {
                System.out.print(nums[left]);
            }
            else
            {
                System.out.print(nums[left] + " -> " + nums[right]);

                if(left + 1 <= right - 1)
                {
                    System.out.print(" -> ");
                }
            }

            left++;
            right--;
        }
    }

    //=========================================================
    // Method : Center to Outside Traversal
    // Purpose : Traverse the array from the center towards
    //           both ends.
    //=========================================================
    void printFromCenter(int[] arr)
    {   
        System.out.println("\n\nPrint From Centre Towards Ends");
        int left;
        int right;

        // Even Length Array
        if(arr.length % 2 == 0)
        {
            left = arr.length / 2 - 1;
            right = arr.length / 2;
        }
        // Odd Length Array
        else
        {
            left = arr.length / 2;
            right = left;
        }

        while(left >= 0 && right < arr.length)
        {
            // Odd length - both pointers at same element
            if(left == right)
            {
                System.out.print(arr[left]);
            }
            // Even length or after first iteration
            else
            {
                System.out.print(arr[left] + " -> " + arr[right]);
            }

            left--;
            right++;

            if(left >= 0 && right < arr.length)
            {
                System.out.print(" -> ");
            }
        }
    }

    public static void main(String[] args)
    {   
        ArrayTraversal obj = new ArrayTraversal();


        int[] nums = {1,2,3,4,5,6,7,8,9};

        obj.printOutsideToInside(nums);

        obj.printFromCenter(nums);
    }
}