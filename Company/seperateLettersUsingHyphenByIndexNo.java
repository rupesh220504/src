package Company;

import java.util.Scanner;

public class seperateLettersUsingHyphenByIndexNo {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        String str = scan.nextLine().toLowerCase();

        System.out.println(expandString(str));
        scan.close();
    }
    public  static String expandString(String s){

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            int repeat = (ch - 'a') + 1;

            for (int j = 0; j < repeat; j++) {
                result.append(ch);
            }
            if(i<s.length()-1){
                result.append("-");
            }
        }
        return result.toString();
    }
}
