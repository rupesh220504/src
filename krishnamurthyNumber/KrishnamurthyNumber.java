package krishnamurthyNumber;

import java.util.Scanner;

public class KrishnamurthyNumber {

    public static void main(String[] args) {
        int num,num1,rem,sum = 0;
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter any Number");
        num = scan.nextInt();

        num1 = num;

        while(num != 0)
        {
            rem = num % 10;
            int fact = 1;
            for (int i = 1; i <= rem; i++) {
                fact = fact * i;
            }
            sum = sum + fact;
            num = num / 10;
        }
        if(sum == num1)
        {
            System.out.println("It is a Krishnamurthy Number");
        }
        else{
            System.out.println("It is not a Krishnamurthy Number");
        }
    }
}
