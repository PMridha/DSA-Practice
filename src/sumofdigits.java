import java.util.*;
public class sumofdigits {
    public static void main (String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter a number:");
        int n = sc.nextInt();
        int sum = n % 10;
        while (n>0)
        {
            if (n/10 == 0)
                {
                    sum = sum + n;
                    n/=10;
                }
            else 
                n/=10;
        }
        System.out.println("Sum of first and last digit: " + sum);
        sc.close();
    }
}
