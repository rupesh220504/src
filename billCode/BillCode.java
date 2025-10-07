package billCode;

import java.util.Scanner;

public class BillCode {
    public static void main(String[] args) {

        int units,bill;

        Scanner scan = new Scanner(System.in);

        System.out.println("Enter Units");
        units = scan.nextInt();

        if(units >= 1 && units <= 100)
        {
           bill = units * 3;
           System.out.println("Bill is Rs : " +bill);
        }
        else if(units >= 101 && units <= 300)
        {
            bill = ( 100 * 3 ) + (units - 100) * 5;
            System.out.println("Bill is Rs : " +bill);
        }
        else if(units > 300 )
        {
            bill = ( 100 * 3 ) + (200 * 5) + (units - 300) * 7;
            System.out.println("Bill is Rs : " +bill);
        }
    }
}
