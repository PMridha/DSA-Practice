import java.util.*;
public class bubblesort
{
    int [] array_sort (int nums[])
    {
        int n = nums.length;
        for (int i = 0 ; i < n-1 ; i++)
        { int swap = 0;
            for (int j = 0 ; j < n-i-1 ; j++)
            {
                if (nums [j] > nums [j+1])
                {
                    swap = 1;
                    int temp = nums [j];
                    nums [j] = nums [j+1];
                    nums [j+1] = temp;
                }
            }
            if (swap==0)
                break;
        }
        return nums;
    }
    public void main (String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.println ("Enter size of array: ");
        int length = sc.nextInt();
        int arr[] = new int [length];
        for (int i = 0 ; i < length ; i++)
        {
            System.out.println("Enter a number: ");
            arr[i]= sc.nextInt();
        }
        System.out.println("Your input array is:\n" + Arrays.toString(arr));
        bubblesort obj = new bubblesort ();
        int [] ans = obj.array_sort (arr);
        System.out.println ("Your sorted array is: \n" + Arrays.toString(ans));
    sc.close();
    }
}