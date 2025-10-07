package method;

import java.util.Scanner;

public class MainClass {
    public static void main(String[] args) {

        int [] m;
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the Size of Marks Array");
        int size = scan.nextInt();

        int arr[] = new int[size];

        System.out.println("Enter Marks in Array");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = scan.nextInt();
        }
        System.out.println("Marks in Array is: ");

        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i] + "\t");
        }

        Student student = new Student();
        student.setMarks(arr);

        int x = student.getTotal();
        System.out.println("Sum of Marks in Array is: " +x);
        int per = student.getPercent(x,size);
        System.out.println("Percent is: " +per);
        System.out.println(student.getGrade(per));
    }
}
