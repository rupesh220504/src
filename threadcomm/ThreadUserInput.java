package threadcomm;

import java.util.Scanner;

public class ThreadUserInput implements Runnable {
    ThreadPrint threadPrint;
    int x;

    public ThreadUserInput(ThreadPrint threadPrint)
    {
        this.threadPrint = threadPrint;
    }

    @Override
    public void run() {
        Scanner scan;
        try
        {
            scan = new Scanner(System.in);

            while(true)
            {
                char ch = scan.next().charAt(0);
                if(ch == 'e') {
                    this.threadPrint.setFlag(false);
                    break;
                }
            }
        }
        catch (Exception ex)
        {
            ex.printStackTrace();
        }
    }

}
