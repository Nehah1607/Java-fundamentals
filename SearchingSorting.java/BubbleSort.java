public class BubbleSort 
{
  //print array
  static void printArray(int[]arr)
  {
    for(int i=0;i<arr.length;i++)
    {
        System.out.println(arr[i]+" ");
    }
    System.out.println();
  }

  //bubble sort logic
  static void bubbleSort(int[]arr) //5,4,3,2,1
  {
    for(int i=0;i<arr.length;i++)
    {
        for(int j=0;j<arr.length-1-i;j++)
        {
            if(arr[j]>arr[j+1])
            {
                int temp=arr[j];
                arr[j]=arr[j+1];
                arr[j+1]=temp;
            }
        }
    }
  }

  public static void main(String[] args) 
  {
    int []arr={5,4,3,2,1};
    System.out.println("Before swapping");
    printArray(arr);
    bubbleSort(arr);
    System.out.println("After sorting");
    printArray(arr);
  }
}
