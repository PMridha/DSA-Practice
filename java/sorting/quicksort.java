import java.util.*;
public class quicksort
{
    public void array_sort(int nums[], int low, int high)
    {
        if (low < high)
        {
            int posn = rearrange (nums, low, high); // places the pivot in its correct spot and divides the array into left (lower) and right (higher) division
            array_sort (nums, low, posn-1); // works on the left part (lower)
            array_sort (nums, posn+1, high); // works on the right part (higher)
        }
        return;
    }
    int rearrange (int arr[], int low, int high)
    {
        int i = low;
        int j = high;
        int pivot = arr[low];
        while (i<j)
        {
            while (i<high && arr[i] <= pivot)
                i++;
            while (j>low && arr[j] > pivot)
                j--;
            if (i<j) //checks if i and j already crossed each other
            {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        arr[low] = arr [j];
        arr[j] = pivot;
        return j; // correct position of pivot
    }
    public static void main (String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.println ("Enter size of array: ");
        int length = sc.nextInt();
        int [] num = new int [length];
        for (int i = 0 ; i < length ; i++)
        {
            System.out.println("Enter a number: ");
            num [i] = sc.nextInt();
        }
        System.out.println("Your input array is:\n" + Arrays.toString(num));
        quicksort obj = new quicksort();
        obj.array_sort(num, 0 , length-1);
        System.out.println ("Your sorted array is:\n" + Arrays.toString(num));
        sc.close ();
    }
}

