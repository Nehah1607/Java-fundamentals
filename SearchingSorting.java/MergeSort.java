public class MergeSort
{
    public static void merge(int[] a, int low, int high, int mid)
    {
        int[] temp = new int[high - low + 1];

        int i = low;
        int j = mid + 1;
        int k = 0;

        while (i <= mid && j <= high)
        {
            if (a[i] <= a[j])
            {
                temp[k] = a[i];
                i++;
            }
            else
            {
                temp[k] = a[j];
                j++;
            }
            k++;
        }

        while (i <= mid)
        {
            temp[k] = a[i];
            i++;
            k++;
            
        }

        while (j <= high)
        {
            temp[k] = a[j];
            j++;
            k++;
        }

        // Copy from temp to original array
        for (i = low, k = 0; i <= high; i++, k++)
        {
            a[i] = temp[k];
        }
    }

    public static void mergesort(int[] a, int low, int high)
    {

        if (low >= high)
        {
            return;
        }

        int mid = low + ((high - low) / 2);

        mergesort(a, low, mid);
        mergesort(a, mid + 1, high);

        merge(a, low, high, mid);
    }

    public static void main(String[] args)
    {
        int[] a = {9, 8, 7, 6, 5, 4, 3, 2, 1, 0};

        int low = 0;
        int high = a.length - 1;

        mergesort(a, low, high);

        for (int i = 0; i < a.length; i++)
        {
            System.out.print(a[i] + " ");
        }
    }
}
