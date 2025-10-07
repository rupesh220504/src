package atmfile;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.Scanner;

public class ReadAtmData {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String data = null;
        String bal = null;
        FileReader fileReader = null;
        BufferedReader bufferedReader = null;
        FileWriter writer = null;
        int attempts = 0;
        boolean authenticated = false;

        try {
            System.out.println("Enter PIN NO:- ");
            int atm = scan.nextInt();
            fileReader = new FileReader("C:\\Users\\VICTUS\\IdeaProjects\\Java\\src\\atmfile\\Pin.txt");
            bufferedReader = new BufferedReader(fileReader);
            data = bufferedReader.readLine();
            int num = Integer.parseInt(data);

            if (atm == num) {
                System.out.println("Your Balance is :-");
                fileReader = new FileReader("C:\\Users\\VICTUS\\IdeaProjects\\Java\\src\\atmfile\\Balance.txt");
                bufferedReader = new BufferedReader(fileReader);
                bal = bufferedReader.readLine();
                int b = Integer.parseInt(bal);
                System.out.println(b);

                System.out.println("1.Withdraw \n2.Deposit \n3.Change Pin");
                int choice = scan.nextInt();
                switch (choice) {
                    case 1: {
                        System.out.println("Enter withdraw amount:");
                        int w = scan.nextInt();
                        fileReader = new FileReader("C:\\Users\\VICTUS\\IdeaProjects\\Java\\src\\atmfile\\Balance.txt");
                        bufferedReader = new BufferedReader(fileReader);
                        bal = bufferedReader.readLine();
                        b = Integer.parseInt(bal);
                        int total = b - w;
                        if (total != 0) {
                            System.out.println("The Amout is Withdraw.......");
                            System.out.println("The balance is : " + total);
                            writer = new FileWriter("C:\\Users\\VICTUS\\IdeaProjects\\Java\\src\\atmfile\\Balance.txt");
                            writer.write(String.valueOf(total));
                            writer.flush();
                        } else {
                            System.out.println("The balance is insufficent...");
                        }
                        break;
                    }

                    case 2: {
                        fileReader = new FileReader("C:\\Users\\VICTUS\\IdeaProjects\\Java\\src\\atmfile\\Balance.txt");
                        bufferedReader = new BufferedReader(fileReader);
                        bal = bufferedReader.readLine();
                        b = Integer.parseInt(bal);
                        System.out.println("Enter the Deposite amount:");
                        int d = scan.nextInt();
                        writer = new FileWriter("C:\\Users\\VICTUS\\IdeaProjects\\Java\\src\\atmfile\\Balance.txt");
                        int deposit = b + d;
                        writer.write(String.valueOf(deposit));
                        writer.flush();
                        System.out.println("The amount is Deposite ");
                        System.out.println("The balance is : " + deposit);
                    }
                    break;
                    case 3: {
                        System.out.println("Enter new pin:-");
                        int pin = scan.nextInt();
                        writer = new FileWriter("C:\\Users\\VICTUS\\IdeaProjects\\Java\\src\\atmfile\\Pin.txt");
                        writer.write(String.valueOf(pin));
                        writer.flush();
                        System.out.println("Pin is successfully change.....");
                        break;
                    }
                }
            } else {
                attempts++;
                System.out.println("Pin is incorrect... Try Again...");
            }
        if (!authenticated) {
            System.out.println("Too many incorrect attempts. Exiting.");
            return;
        }
    }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
}