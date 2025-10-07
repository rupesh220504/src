package table;

import java.util.Scanner;

public class table {

    public static void main(String[] args) {

        int num,mul;

        Scanner scan = new Scanner(System.in);

        System.out.println("Enter Number ");
        num = scan.nextInt();

        for (int i = 1; i < 11; i++) {
            mul = num * i;

            System.out.println(+mul);
        }
    }
}
