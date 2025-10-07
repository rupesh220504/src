package Company;

import java.util.Scanner;

public class CourseAvailability {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter no of Course: ");
        int n = scan.nextInt();
        scan.nextLine();

        if(n <= 0 || n > 20){
            System.out.println("Invalid Range");
            return;
        }
        String[] courses = new String[n];
        System.out.println("Enter course names; ");
        for (int i = 0; i < n; i++) {
            courses[i]=scan.nextLine();
        }
        System.out.print("Enter the course to be searched: ");
        String search = scan.nextLine();

        boolean found = false;
        for(String c : courses){
            if(c.equalsIgnoreCase(search)){
                found = true;
                break;
            }
        }
        if(found){
            System.out.println(search+" course is available");
        }else {
            System.out.println(search+" course is not available");
        }
    }
}
