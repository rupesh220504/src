package Company;

import java.util.Scanner;

public class PrimeInRange {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int a = scan.nextInt();
        int b = scan.nextInt();

        if(a <= 0 || b <= 0 || a >= b || (b-a) <= 0){
            System.out.println("Provide Valid Input");
            return;
        }
        for (int i = a; i < b; i++) {
            int j = 2;
            boolean isPrime = true;

            if(i == 1){
                continue;
            }
            while (j <= i/2){
                if(i % j == 0){
                    isPrime = false;
                    break;
                }
                j++;
            }
            if(isPrime){
                System.out.println(i + "");
            }

        }
    }
}
