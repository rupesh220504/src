package Company;

import java.util.Scanner;

public class SalaryIncrementationOnRating {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter the salary");
        double salary = scan.nextDouble();

        System.out.println("enter the Performance Appraisal rating");
        double rating = scan.nextDouble();

        if(salary <= 0 || rating < 1 || rating > 5){
            System.out.println("Invalid Input");
            return;
        }
        double incrementSalary = salary;

        if(rating >= 1 && rating <= 3){
            incrementSalary += salary * 0.10;
        } else if (rating > 3 && rating <= 4) {
            incrementSalary += salary * 0.25;
        } else if (rating > 4 && rating <=5) {
            incrementSalary += salary * 0.30;
        }
        System.out.println(String.format("%.0f",incrementSalary));
    }
}
