package rectangleConstructor;

public class Retangle {
    private double length,breadth;

    //use a parameterized constructor for intializing lenght and breadth

    public double getArea(float l,float b)
    {
         float area = l * b;
         return area;
    }
    public double getPeri(float l,float b)
    {
        float peri = (l + b) * 2;
        return peri;
    }

}
