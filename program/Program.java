package program;

import java.util.Scanner;

public class Program {

    public void factorial()
    {
        int num,fact = 1;
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter any Number");
        num = scan.nextInt();

        for (int i = 1; i <= num ; i++) {
            fact = fact * i;
        }
        System.out.println("Factoril is: "+fact);
    }

    public static void main(String[] args) {
        Program pro = new Program();
        pro.factorial();
    }
}
