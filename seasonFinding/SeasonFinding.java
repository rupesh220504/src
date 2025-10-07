package seasonFinding;

import java.util.Scanner;

public class SeasonFinding {

    public static void main(String[] args) {

        int num;
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter Month Number");
        num = scan.nextInt();

        if(num>=3 && num<=5)
        {
            System.out.println("Summer Season");
        }
        else if(num>=6 && num<=8)
        {
            System.out.println("Rainy Season");
        }
        else if(num>=9 && num<=11)
        {
            System.out.println("Autom Season");
        }
        else if(num==12 || num==1 || num==2)
        {
            System.out.println("Winter Season");
        }
    }
}
