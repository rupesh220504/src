package greatestInArray;

import java.util.Scanner;

public class GreatestInArray {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter Size");
        int size = scan.nextInt();

        int arr[] = new int[size];

        System.out.println("Enter Array");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = scan.nextInt();
        }
        System.out.println("Array is: ");            // Arrays.sort(arr);
                                                     // System.out.println("Largest Num is: " +arr[arr.length - 1]);
        int grt = arr[0];

        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i] + "\t");
        }
        for (int i = 0; i < arr.length ; i++) {
            if(arr[0] < arr[i])
            {
                grt = arr[i];
            }
        }
        System.out.println("Greatest is : "+grt);
    }
}
