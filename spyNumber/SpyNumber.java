package spyNumber;

import java.util.Scanner;

public class SpyNumber {

    public static void main(String[] args) {

        int num,rem = 0,sum = 0,prod = 1 ;
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter any Number");
        num = scan.nextInt();

        while(num != 0)
        {
            num = num % 10;
            sum = sum + rem ;
            prod = prod * rem;
            num = num /10;
        }
        if(sum == prod)
        {
            System.out.println("It is a Spy Number");
        }
        else {
            System.out.println("It is not a Spy Number");
        }

    }
}
