package inheritance1;

import java.util.Scanner;

public class Program {
    public static void main(String[] args) {

        Student student = new Student();
        student.setAge(4);
        student.setName("Rupesh");
        student.setRno(34);
        student.setSem(4);
        student.setDept("IT");

        System.out.println(+student.getAge());
        System.out.println(student.getName());
        System.out.println(+student.getRno());
        System.out.println(+student.getSem());
        System.out.println(student.getDept());

    }
}
