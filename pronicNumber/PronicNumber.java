package pronicNumber;

import java.util.Scanner;

import static java.lang.Math.sqrt;

public class PronicNumber {

    public static void main(String[] args) {

        int num;

        Scanner scan = new Scanner(System.in);
        System.out.println("Enter Any Number");
        num = scan.nextInt();

        int n = (int) Math.sqrt(num);

        if(n*(n+1)==num){
            System.out.println("It is a pronic number");
        }
        else
            System.out.println("It is not a pronic number");
    }
}
