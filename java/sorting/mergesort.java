import java.util.*;
public class mergesort
{
    public void divide (int arr[], int start, int end)
    {
        if (start >= end)
            return;
        int mid = start + (end-start)/2; //finds middle point
        divide (arr, start,mid); // works on the left side of the array
        divide (arr, mid+1, end); // works on the right side of the array
        merge (arr, start, mid, end);
    }
private void merge (int arr[], int start, int mid, int end)
{
    int [] left = new int [mid-start+1]; //stores all of the left sorted elements, initially only 1 element
    int [] right = new int [end-mid]; //stores all of the right sorted elements, initially only 1 element
    for (int i = 0 ; i < left.length;i++)
        left [i] = arr [start+i];
    for (int i = 0 ; i<right.length;i++)
        right[i] = arr[mid+i+1];
    int leftIndex = 0;
    int rightIndex = 0;
    int writeIndex = start;
    while (leftIndex < left.length && rightIndex < right.length)
    {
        if (left [leftIndex] <= right [rightIndex]) //comparing between left and right for smaller element
        { arr [writeIndex] = left [leftIndex]; //stores the smaller of the two between left and right arrays
            writeIndex++;
            leftIndex++;
        }
        else 
        {
            arr[writeIndex] = right [rightIndex];
            writeIndex++;
            rightIndex++;
        }
    }
        while (leftIndex < left.length) //stores the left out elements 
        {
            arr [writeIndex] = left [leftIndex];
            leftIndex++;
            writeIndex++;
        }
        while (rightIndex < right.length) //stores all the remaining elements
        {
            arr [writeIndex] = right [rightIndex];
            rightIndex++;
            writeIndex++;
        }
    }
public static void main (String args[])
{
    Scanner sc = new Scanner (System.in);
    System.out.println("Enter size of array: ");
    int length = sc.nextInt();
    int [] nums = new int [length];
    for (int i = 0 ; i < length ; i++)
    {
        System.out.print("Enter a number:\n");
        nums[i] = sc.nextInt();
    }
    System.out.println("The input array is:\n" + Arrays.toString (nums));
    mergesort obj = new mergesort (); //creating an object
    obj.divide (nums, 0, nums.length-1);
    System.out.println("The sorted array is:\n" + Arrays.toString (nums));
    sc.close();
  }
}


    