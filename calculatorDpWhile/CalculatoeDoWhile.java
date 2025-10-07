package calculatorDpWhile;

import java.util.Scanner;

public class CalculatoeDoWhile {

    public static void main(String[] args) {
        int n1,n2,n3,ch;

        Scanner scan = new Scanner(System.in);

        do {
            System.out.println("1.Add \n2.Sub \n3.Exit \n");
            ch = scan.nextInt();

            switch (ch){
                case 1:

                    System.out.println("Enter two numbers");
                    n1 = scan.nextInt();
                    n2 = scan.nextInt();
                    n3 = n1 +  n2;
                    System.out.println("Add is: "+n3);
                    break;
                case 2:
                    System.out.println("Enter two numbers");
                    n1 = scan.nextInt();
                    n2 = scan.nextInt();
                    n3 = n1 - n2;
                    System.out.println("Sub is: "+n3);
                    break;
                case 3:
                    System.out.println("Exit");
                   break;
                default:
                    System.out.println("Invalid choice");
            }

        }while(ch < 3);

    }
}
