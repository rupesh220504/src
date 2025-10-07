package secondLargestInArray1;

import java.util.Arrays;
import java.util.Scanner;

public class SecondLargestInArray1 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter Size");
        int size = scan.nextInt();

        int arr[] = new int[size];

        System.out.println("Enter Array");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = scan.nextInt();
        }

         Arrays.sort(arr);
         System.out.println("Largest Num is: " +arr[arr.length - 1]);
    }
}
