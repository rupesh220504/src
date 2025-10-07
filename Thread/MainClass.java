package Thread;

public class MainClass {
    public static void main(String[] args) {

        try
        {
            System.out.println("Main Thread Starts ");

            ThreadOne one = new ThreadOne();
            ThreadTwo two = new ThreadTwo();

            one.start();
            two.start();

            one.join();
            two.join();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
        finally {
            System.out.println("Main Thread Ends ");
        }
    }
}
