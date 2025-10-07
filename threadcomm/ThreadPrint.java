package threadcomm;

public class ThreadPrint implements Runnable {

    private boolean flag;
    /**
     * Constructor : sets flag to true
     */
    public ThreadPrint()
    {
        flag = true;
    }
    public void setFlag(boolean flag) {
        this.flag = flag;
    }
    @Override
    public void run() {
        try
        {
            while(flag)
            {
                System.out.println("Hello ");
                Thread.sleep(1000);
            }
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }

}
