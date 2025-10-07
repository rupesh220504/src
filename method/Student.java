package method;

public class Student {

    private int marks[];

    public  void setMarks(int[] m)
    {
        for (int i = 0; i < m.length; i++) {
            marks = new int [m.length];

            for (i = 0; i < m.length; i++) {
                marks[i] = m[i];
            }
        }
    }
    public  int getTotal()
    {
        int sum = 0;
        for (int i = 0; i < marks.length; i++) {
            sum = sum + marks[i];
        }
        return sum;
    }
    public int getPercent(int sum ,int size)
    {
        int per = (sum / size);
        return per;
    }
    public char getGrade(int per)
    {
        if(per > 80)
        {
            System.out.println("A");
        } else if (per >= 61 && per <= 80)
        {
            System.out.println("B");
        } else if (per >= 41 && per <= 60)
        {
            System.out.println("C");
        }
        else{
            System.out.println("Fail");
        }
        return 0;
    }

}
