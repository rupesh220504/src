package Company;

import java.util.Scanner;

public class CollegePlacement {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter the no of students placed in CSE:");
        int CSE = scan.nextInt();
        System.out.println("Enter the no of students placed in ECE:");
        int ECE = scan.nextInt();
        System.out.println("Enter the no of students placed in MECH:");
        int MECH = scan.nextInt();

        System.out.println("Higest placement");

        if(CSE == ECE && ECE == MECH){
            System.out.println("None of the department has got the highest placement");
        }
        else if(CSE >= ECE && CSE >= MECH){
            System.out.println("CSE");
        }else if(ECE >= CSE && ECE >= MECH){
            System.out.println("ECE");
        }else if(MECH >= CSE && MECH >= ECE){
            System.out.println("MECH");
        }
    }
}
