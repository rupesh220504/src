package Company;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class FindFactor {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        if(!scan.hasNextLong())
            return;
        long n = scan.nextInt();

        if(n==0){
            System.out.println("No Factors");
            return;
        }
        n =Math.abs(n);

        ArrayList<Long> factors = new ArrayList<>();
        long r = (long)Math.sqrt(n);

        for (long i = 1; i < r; i++) {
            if(n % i == 0){
                factors.add(i);
                long j = n/i;
                if(j != i){
                    factors.add(j);
                }
            }
        }
        Collections.sort(factors);

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < factors.size(); i++) {
            System.out.print(factors.get(i));
            if(i < factors.size() - 1){
                System.out.print(", ");
            }
        }
        System.out.println(sb.toString());
    }
}
