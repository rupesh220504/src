package textFile;

import java.io.BufferedReader;
import java.io.FileReader;

public class FileReadDemo {
    public static void main(String[] args) {

        String data = null;
        FileReader fileReader = null;
        BufferedReader bufferedReader = null;

        try
        {
            fileReader = new FileReader("C:\\Users\\VICTUS\\IdeaProjects\\Java\\src\\textFile\\Drives.txt");
            bufferedReader = new BufferedReader(fileReader);

            while ((data = bufferedReader.readLine() ) != null)
            {
                System.out.println(data);
            }


        }
        catch (Exception ex)
        {

        }
    }
}