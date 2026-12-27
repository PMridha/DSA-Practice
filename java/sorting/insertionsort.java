import java.util.*;
public class insertionsort
{
    public int[] array_sorrt( int nums[])
    {
        int length = nums.length;
        for (int index = 1; index < length ; index ++)
        {
            int key = nums[index]; //stores the current number being checked
            int pos = index-1;
            while ( pos >=0 && key < nums [pos])
            {
                nums[pos+1] = nums [pos]; //moves the numbers to the right on a correct pass
                pos--; //checks with the number another index on the left in the next pass
            }
            nums[pos+1] = key; //inserts the number in its correct position
        }
        return nums;
    }
    public static void main (String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter length of array: ");
        int length = sc.nextInt();
        int [] arr =  new int [length];
        for (int i = 0 ; i < length; i++)
        {
            System.out.println ("Enter a number: ");
            arr [i] = sc.nextInt();
        }
        System.out.println("Your input array is: \n" + Arrays.toString(arr));
        insertionsort obj = new insertionsort();
        int[] arr_sort = obj.array_sorrt(arr);
        System.out.println("Your sorted array is: \n"+ Arrays.toString(arr_sort));
        sc.close ();
    }
}
