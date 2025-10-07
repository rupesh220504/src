package sunOfArray;

import java.util.Scanner;

public class SumOfArray {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter Size");
        int size = scan.nextInt();

        int arr[] = new int[size];

        System.out.println("Enter Array");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = scan.nextInt();
        }
        System.out.println("Array is: ");
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i] + "\t");
            sum = sum + arr[i];
        }
        System.out.println("Sum is : "+sum);
    }
}
