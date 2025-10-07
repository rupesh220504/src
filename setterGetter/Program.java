package setterGetter;

import setGet.Student;

import java.util.Scanner;

public class Program {

    public static void main(String[] args) {
        setterGetter.Student[]studentarr = new setterGetter.Student[3];

        int sem,rno;
        String name,dept;
        float per;
        Scanner scan = new Scanner(System.in);

        for (int i = 0; i < studentarr.length; i++) {
            System.out.println("Enter Sem And Roll No.");
            sem = scan.nextInt();
            rno = scan.nextInt();

            System.out.println("Enter Name And Department");
            name = scan.next();
            dept = scan.next();

            System.out.println("Enter Percent");
            per = scan.nextFloat();

            studentarr[i]  = new setterGetter.Student();

            studentarr[i].setSem(sem);
            studentarr[i].setRno(rno);
            studentarr[i].setName(name);
            studentarr[i].setDept(dept);
            studentarr[i].setPer(per);

        }
        System.out.println("Enter name Search ");
        String n = scan.next();

        for (int i = 0; i < studentarr.length; i++) {
            if(studentarr[i].getName().equalsIgnoreCase(n) == true)
            {
                System.out.println("Sem is: " +studentarr[i].getSem());
                System.out.println("Roll No: " +studentarr[i].getRno());
                System.out.println("Name is: " +studentarr[i].getName());
                System.out.println("Department is: " +studentarr[i].getDept());
                System.out.println("Percent are: " +studentarr[i].getPer());
            }
        }

    }
}

