package Thread;

public class ThreadOne extends Thread{
    @Override
    public void run()
    {
        try
        {
            System.out.println("ThreadOne Started ");
            for(int i = 1; i<=10 ; i++)
            {
                System.out.println("Thread One i = " + i );
                Thread.sleep(1000);
            }
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
        finally {
            System.out.println("ThreadOne Ends ");
        }
    }

}
