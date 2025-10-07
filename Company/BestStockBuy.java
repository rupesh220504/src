package Company;

import java.util.Scanner;

public class BestStockBuy {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int N = scan.nextInt();

        int[] changes = new int[N];

        for (int i = 0; i < N; i++) {
            changes[i] = scan.nextInt();
        }
        long price = 0;

        long minPrice = Long.MAX_VALUE;

        for (int i = 0; i < N; i++) {
            price += changes[i];
            if(price < minPrice){
                minPrice = price;
            }
        }
        System.out.println(minPrice);
    }
}
