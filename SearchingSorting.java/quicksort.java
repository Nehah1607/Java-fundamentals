public class quicksort
{     
    static  void quickSort(int []array,int low ,int high)
    {
        if(low>=high)
        {
            return;
        }
        
            int pivotIndex=partition(array,low,high);
            quickSort(array, low, pivotIndex-1);
            quickSort(array, pivotIndex+1,high);

    } 
    static  int partition(int[]array,int low,int high)
    {
        int pivot=low;
        int i=low+1;
        int j=array.length-1;

        while(i<=j)
        {
            while((i<=high) && (array[i]<array[pivot]))
            {
                i++;
            }
            while((j>=low)&&(array[j]>array[pivot]))
            {
                j--;
            }
            if(i<j)
            {
            int temp=array[i];
            array[i]=array[j];
            array[j]=temp;
            i++;
            j--;
            }
        }
        int temp = array[pivot];
        array[pivot]=array[j];
        array[j]=temp;
      
        return j;
    }
  
    public static void main(String[] args) 
    {
        int []array={30,60,25,15,90,10};
        quickSort(array,0,array.length-1);
        for(int i=0;i<array.length;i++)
        {
            System.out.println(array[i]);
        }
    }
}
