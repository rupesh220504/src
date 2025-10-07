package sumOfDigits;

import java.util.Scanner;

public class SimOfDigits {

    public static void main(String[] args) {

        int num,sum = 0,rem;
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter any Number");
        num = scan.nextInt();

        while(num != 0)
        {
            rem = num % 10;
            sum = sum + rem ;
            num = num / 10;
        }
        System.out.println("Sum is: " +sum);
    }
}
