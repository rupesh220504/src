package boolIsEven;

import java.util.Scanner;

public class BoolIsEven {
    public boolean isEven(int num)
    {
        if(num % 2 == 0)
        {
            return true;
        }
        else{
            return false;
        }
    }

    public static void main(String[] args) {
        int num;
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter any Number");
        num = scan.nextInt();

        BoolIsEven obj = new BoolIsEven();
        System.out.println(obj.isEven(num));
    }
}
