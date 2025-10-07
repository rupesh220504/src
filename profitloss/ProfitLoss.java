package profitloss;

import java.util.Scanner;

public class ProfitLoss {

    public static void main(String[] args) {

        int cp,sp,pro,loss;
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter Cost Price");
        cp = scan.nextInt();

        System.out.println("Enter Selling Price");
        sp = scan.nextInt();

        if(cp>sp)
        {
            loss =cp-sp;
            System.out.println("Loss of Rs " +loss );
        }
        else if(cp<sp)
        {
            pro = sp-cp;
            System.out.println("Profit of Rs " +pro);
        }
        else
        {
            System.out.println("No Loss No Profit");
        }

    }
}
