package methodsObj;

import java.util.Scanner;

public class MainClass {

    public static void main(String[] args) {
         float l,b;
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter Length And Breadth");
        l = scan.nextFloat();
        b = scan.nextFloat();
        Rectangle rec = new Rectangle();
        rec.setLB(l,b);

        System.out.println("Area of Rectangle is: " + rec.getArea());
        System.out.println("Perimeter of Rectangle is: " + rec.getPeri());

    }
}
