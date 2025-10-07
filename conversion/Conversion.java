package conversion;

import java.util.Scanner;

public class Conversion {

    public static void main(String[] args) {

        float c,f;
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter Temperature in Celcius");
        c = scan.nextFloat();

        f = (c*9/5)+ 32;
        
        System.out.println("Temperature in F is" + f);

    }
}
