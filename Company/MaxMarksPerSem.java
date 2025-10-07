package Company;

import java.util.Scanner;

public class MaxMarksPerSem {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter numbers of semesters");
        int semesters = scan.nextInt();

        int[] maxMarks = new int[semesters];

        for (int i = 0; i < semesters; i++) {
            System.out.println("Enter the number of subjects in semester " + (i+1) +": ");
            int subjects = scan.nextInt();
            int maxMark = -1;

            System.out.println("Enter marks obtained in semester"+ (i+1) +":");
            for (int j = 0; j < subjects ; j++) {
                int mark = scan.nextInt();

                if(mark < 0 || mark > 100){
                    System.out.println("You have entered Invalid marks.");
                    return;
                }
                if(mark > maxMark){
                    maxMark = mark;
                }
            }
            maxMarks[i] = maxMark;

        }
        for (int i = 0; i < semesters; i++) {
            System.out.println("Maximum mark in "+ (i+1) + " semester: " +maxMarks[i]);
        }
       scan.close();
    }
}
