package Thread;

public class ThreadTwo extends Thread{
    @Override
    public void run() {
        try {
            System.out.println("ThreadTw Started ");
            for (int i = 1; i <= 10; i++) {
                System.out.println("Thread Two i = " + i);
                Thread.sleep(1000);
            }


        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            System.out.println("ThreadTwo Ends ");
        }
    }
}
