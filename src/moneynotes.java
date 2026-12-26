import java.util.Scanner;
public class moneynotes {
    public static void main (String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter the amount: ");
        int money = sc.nextInt();
        int notes [] = {500, 100, 50, 20, 10, 5, 2, 1};
        for (int i = 0 ; i < 8 ; i++)
            {
                System.out.println(notes[i] + " = " + money/notes[i]);
                money = money % notes[i];
            } 
        sc.close();
    }
}
