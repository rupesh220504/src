package enumDemo;

public class EnumDemo {
    enum WeekDays
    {
        Sunday,
        Monday,
        Tuesday,
        Wednesday,
        Thursday,
        Friday,
        Saturday,
        InvalidDay
    }
    public static WeekDays getDay(int n)
    {
        if(n == 1)
            return WeekDays.Sunday;
        else if(n == 2)
            return WeekDays.Monday;
        else if(n == 3)
            return WeekDays.Tuesday;
        else if(n == 4)
            return WeekDays.Wednesday;
        else if(n == 5)
            return WeekDays.Thursday;
        else if(n == 6)
            return WeekDays.Friday;
        else if(n == 7)
            return WeekDays.Saturday;
        else
            return WeekDays.InvalidDay;
    }
    public static void main(String[] args)
    {
        WeekDays w = EnumDemo.getDay(6);
        System.out.println(w);
    }
}
