import java.util.*;
public class linearsearch {
    public int index_point (int nums[], int item)
    {
       int length = nums.length;
       for (int i=0 ; i < length; i++)
       {
        if (nums[i] == item) //searches each element one by one linearly
            return i;
    }
    return -1; //if no element found
    }
    public static void main (String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter length of array: ");
        int n = sc.nextInt();
        int [] arr = new int [n];
        for (int i = 0 ; i< n ; i++)
        {
            System.out.println("Enter a number: ");
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter number to be searched: ");
        int item = sc.nextInt();
        linearsearch obj = new linearsearch();
        int index = obj.index_point(arr, item);
        System.out.println("Your input array is:\n" + Arrays.toString(arr));
        if (index != -1)
        System.out.println("The index of the element is: " +index);
    else
        System.out.println ("Element not found in array.");
    sc.close();
   }  
}
