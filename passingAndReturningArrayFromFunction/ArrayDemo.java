package passingAndReturningArrayFromFunction;

import java.util.Scanner;

public class ArrayDemo {
    public int[] showArray(int arr[])  //10  20  30 40 50
    {
        int b[] = new int[arr.length];    //11  21  31 41 51

        for (int i = 0; i < arr.length; i++)
        {
            b[i] = arr[i] + 1;
        }

        return b;
    }
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        System.out.println("Enter size ");
        int size = scan.nextInt();
        int arr[] = new int[size];  //5

        System.out.println("Enter array ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = scan.nextInt();     //12  90  78  56  34
        }

        ArrayDemo arrayDemo = new ArrayDemo();
        int b[] = arrayDemo.showArray(arr);
        for (int i = 0; i < b.length; i++) {
            System.out.print(b[i] + "\t");
        }

    }

    }
