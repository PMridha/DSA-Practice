import java.util.Scanner;
public class alphachar {
    public static void main (String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.println ("Enter a character: ");
        char c = sc.next().charAt(0);
        if ((int)c >= 49 && (int) c <=57)
            System.out.println("The input was a digit.");
        else if ((int) c >= 97 && (int) c <=122 || (int) c >= 65 && (int) c <= 90)
            System.out.println("The input was a charcter.");
        else
            System.out.println("The input was a special character.");
        sc.close();
    }
}

