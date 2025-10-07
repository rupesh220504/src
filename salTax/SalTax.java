package salTax;

import java.util.Scanner;

public class SalTax {

    public static void main(String[] args) {

        double sal,tax;

        Scanner scan = new Scanner(System.in);

        System.out.println("Enter Salary");
        sal = scan.nextInt();

        if(sal>1 && sal<150000)
        {
            System.out.println("No Tax");
        }
        else if(sal>150001 && sal<300000)
        {
            tax = 0.1 * sal;
            System.out.println("Tax is Rs :" +tax);
        }
        else if(sal>300001 && sal<500000)
        {
            tax = 0.2 * sal;
            System.out.println("Tax is Rs :" +tax);
        }
        else if(sal>500000)
        {
            tax = 0.3 * sal;
            System.out.println("Tax is Rs :" +tax);
        }
    }
}
