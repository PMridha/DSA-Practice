import java.util.Scanner;
public class electricitycharge {
    public static void main (String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter units of current used: ");
        int unit = sc.nextInt();
        double charge = 0;
        if (unit <=50)
            charge = unit*0.50;
        else if (unit <=150)
            charge = (50)*0.50 + (unit-50)*0.75;
        else if (unit <=250)
            charge = 50*0.50 + 100*0.75 + (unit-150)*1.20;
        else 
            charge = 50*0.50 + 100*0.75 + 100*1.20 + (unit-250)*1.50;
        System.out.println("The cost is: " + charge);
        System.out.println("Additional surcharge: " + charge*0.2);
        System.out.println("Total bill: " + (charge+charge*0.2));
        sc.close();
    }
}
