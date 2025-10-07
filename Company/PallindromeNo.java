package Company;

import java.util.Scanner;

public class PallindromeNo {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int num = scan.nextInt();

        int num1 = num;
        int rev = 0;
        if(num < 0){
            System.out.println("Invalid Input");
        }
        while(num > 0){
            int rem = num % 10;
            rev = rev  * 10 + rem;
            num = num / 10;
        }
        if(num1 == rev){
            System.out.println("Palindrome");
        }
        else{
            System.out.println("Not a Palindrome");
        }
    }
}
