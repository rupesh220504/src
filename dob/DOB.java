package dob;

import java.util.Scanner;

public class DOB {

    public static void showDOB()
    {
        int year,month,day;
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter year of Birth");
        year = scan.nextInt();
        System.out.println("Enter month of Birth");
        month = scan.nextInt();
        System.out.println("Enter day of Birth");
        day = scan.nextInt();

        


    }
    public static void main(String[] args) {
        DOB.showDOB();

    }
}
