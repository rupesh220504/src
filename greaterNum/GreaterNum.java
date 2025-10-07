package greaterNum;

import java.util.Scanner;

public class GreaterNum {
    public static void main(String[] args) {

        int a,b,c;
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter A");
        a = scan.nextInt();

        System.out.println("Enter B");
        b = scan.nextInt();

        System.out.println("Enter C");
        c = scan.nextInt();

        if(a>b && a>c)
        {
            System.out.println("A is Greatest");
        }
        if(b>c && b>a)
        {
            System.out.println("B is Greatest");
        }
        if(c>b && c>a)
        {
            System.out.println("C is Greatest");
        }

    }
}
