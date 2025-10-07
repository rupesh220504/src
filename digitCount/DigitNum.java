package digitCount;

import java.util.Scanner;

public class DigitNum {

    public static void main(String[] args) {
        int num;
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter any Number");
        num = scan.nextInt();

        int count = 0;

        while(num != 0)
        {
            num = num / 10;
            count++;
        }
        System.out.println("Digit is: " +count);

    }
}
