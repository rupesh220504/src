package callLog;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter CallDetails: ");

        String pattern = scan.next();
        String[] parts = pattern.split(":");
        String part1 = parts[0];
        String part2 = parts[1];
        String part3 = parts[2];
        CallDetails ca = new CallDetails();

        System.out.println("The ID is : " + ca.getID(part1));
        System.out.println("The Number is : " + ca.getNumber(part2));
        System.out.println("The Duration is : " + ca.getDuration(part3));
    }
}
