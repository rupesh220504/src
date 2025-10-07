package setGet;

import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Student []studentarr = new Student[3];

        int rno;
        String name;
        Scanner scan = new Scanner(System.in);

        for (int i = 0; i < studentarr.length; i++) {
            System.out.println("Enter Roll No. And Name");
            rno = scan.nextInt();
            name = scan.next();

            studentarr[i]  = new Student();
            studentarr[i].setRno(rno);
            studentarr[i].setName(name);
        }
        System.out.println("Enter name Search ");
        String n = scan.next();

        for (int i = 0; i < studentarr.length; i++) {
            if(studentarr[i].getName().equals(n) == true)
            {
                System.out.println("Roll No: " +studentarr[i].getRno());
                System.out.println("Name is: " +studentarr[i].getName());
            }
        }

    }
}
