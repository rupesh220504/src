package passingArrayToMethod;

import java.util.Scanner;

public class PassingArrayTOMethod {

    public void showArray(int arr[])
    {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] +"\t");
        }
    }
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        System.out.println("Enter Size");
        int size = scan.nextInt();
        int arr[] = new int[size];

        System.out.println("Enter Array");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = scan.nextInt();

            PassingArrayTOMethod array = new PassingArrayTOMethod();
            array.showArray(arr);
        }
    }
}
