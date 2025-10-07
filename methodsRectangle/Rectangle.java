package methodsRectangle;

import java.util.Scanner;

public class Rectangle {
    public float area(float l,float b)
    {
        float area = l * b;
        return area;
    }

    public static void main(String[] args) {
        float l,b,area;
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter Length And Breadth");
        l = scan.nextFloat();
        b = scan.nextFloat();

        Rectangle R = new Rectangle();
        area = R.area(l,b);
        System.out.println("Area of Rectangle is : "+area);
    }
}
