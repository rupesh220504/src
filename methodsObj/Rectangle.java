package methodsObj;

public class Rectangle {

    private float length,breadth;

    public float setLB(float l ,float b)
    {
        length = l;
        breadth = b;
        return 0;
    }
    public float getArea()
    {
        return length * breadth;
    }
    public float getPeri()
    {
        return (length + breadth) * 2;
    }
}
