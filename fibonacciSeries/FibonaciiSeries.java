package fibonacciSeries;

import java.util.Scanner;

public class FibonaciiSeries {

    public static void main(String[] args) {
        int num,first = 0,second = 1,sum;

        Scanner scan = new Scanner(System.in);

        System.out.println("Enter Number");
        num = scan.nextInt();

        System.out.println(+first );
        System.out.println(+second);

        for (int i = 0; i < num-2; i++) {

            sum = first + second;

            System.out.println(+sum);

            first = second;
            second = sum;
        }

    }
}
