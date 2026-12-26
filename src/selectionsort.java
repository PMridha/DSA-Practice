import java.util.*;
public class selectionsort
{
    public int[] sortedarray (int nums[])
    {
        int n = nums.length;
        for (int index = 0 ; index <n-1 ; index++)
        {
            int key = nums [index];
            int pos = index;
            for (int check = index+1 ; check < n ; check ++)
            {
                if (key > nums [check])
                {
                    pos = check ;
                    key = nums [check];
                }
            }
            int temp = nums [index];
            nums [index] = key;
            nums [pos] = temp;
        }
        return nums;
    }
    public static void main (String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter size of array: ");
        int length = sc.nextInt ();
        int arr[] = new int [length];
        for (int i = 0 ; i < length ; i++)
        {
            System.out.println ("Enter a number: ");
            arr[i]= sc.nextInt();
        }
        System.out.println ("Your input array is: " + Arrays.toString(arr));
        selectionsort obj = new selectionsort ();
        int ans [] = obj.sortedarray (arr);
        System.out.println ("Your sorted array is: " + Arrays.toString(ans));
    sc.close ();
    }
}