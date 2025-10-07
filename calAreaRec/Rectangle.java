package calAreaRec;

import java.util.Scanner;

public class Rectangle {

    private float length,breadth,area,peri;

    public void read()
    {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter Length And Breadth");
        length = scan.nextFloat();
        breadth = scan.nextFloat();
    }
    public void area()
    {
        area  = length * breadth;
        System.out.println("Area is: "+area);
    }
    public void peri()
    {
        peri = (length + breadth) * 2;
        System.out.println("Perimeter is: "+peri);
    }
}
