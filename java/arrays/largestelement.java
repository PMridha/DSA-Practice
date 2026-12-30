import java.util.*;
public class largestelement
{
    public static void main (String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter size of array: ");
        int length = sc.nextInt();
        int [] arr = new int [length];
        for (int i = 0 ; i < length; i++)
        {
            System.out.println("Enter a number: ");
            arr[i]= sc.nextInt();
        }
        int max = 0;
        System.out.println("Your input array is: \n" + Arrays.toString(arr));
        for (int i = 0 ; i < length; i++)
        {
            if ( i == 0 || arr[i] > max)
                max = arr[i];
        }
        System.out.println("The largest element is: " + max);
        sc.close();
    }
}

