package rectangleConstructor;

import java.util.Scanner;

public class Program {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter Length & Breadth");
        float l = scan.nextFloat();
        float b = scan.nextFloat();
        Retangle r = new Retangle();

        System.out.println("Area of Rectangle is: " +r.getArea(l,b));

        System.out.println("Perimeter of Rectangle is: " +r.getPeri(l,b));
    }
}
