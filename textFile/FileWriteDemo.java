package textFile;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileWriteDemo {
    public static void main(String[] args) throws IOException {
        File file = null;
        FileWriter writer = null;
        Scanner scan = null;
        String data = null;
        try
        {
            file = new File("C:\\Users\\VICTUS\\IdeaProjects\\Java\\src\\textFile\\Drives.txt");
            writer = new FileWriter(file) ;
            scan = new Scanner(System.in);
            data = scan.nextLine();

            writer.write(data);

        } catch (Exception e) {
            e.printStackTrace();
        }
        finally
        {
            try{
                writer.close();
            }
            catch (IOException e){
                throw new RuntimeException();
            }
            scan.close();
        }
    }
}
