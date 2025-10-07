package Company;

import java.util.Scanner;

public class AsciiCode {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter the Digits (4 values):");
        int[] digits = new int[4];

        for(int i=0; i<4; i++){
            digits[i] = scan.nextInt();
        }

        for (int i = 0; i < 4; i++) {
            char ch = (char) digits[i];
            System.out.println(digits[i] +"-" +ch );
        }
       scan.close();
    }
}
