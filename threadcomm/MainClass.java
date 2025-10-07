package threadcomm;

public class MainClass {
    public static void main(String[] args) {
        try {
            ThreadPrint threadPrint = new ThreadPrint();
            ThreadUserInput threadUserInput = new ThreadUserInput(threadPrint);

            Thread t1 = new Thread(threadPrint);
            Thread t2 = new Thread(threadUserInput);


            t1.start();
            t2.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
