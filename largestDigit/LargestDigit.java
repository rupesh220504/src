package largestDigit;

import java.util.Scanner;

public class LargestDigit {
    public static void main(String[] args) {

        int num,rem,l=0;
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter any Number");
        num = scan.nextInt();

        while(num != 0)
        {
            rem=num%10;
            if(rem>l)
            {
                l=rem;
            }
            num=num/10;
        }
        System.out.println("Greatest Didit: "+l);
        }
}
