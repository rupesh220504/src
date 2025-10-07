package starPyramid;

public class StarPyramid {

    public static void main(String[] args) {

        for (int i = 1; i <= 5; i++) {             //   int i = 5; i >= 1; i--
            for (int j =1; j <= 9; j++) {

                if(j >= 11-2 * i )             //     j>=i && j<=10-i
                {
                    System.out.print(" *");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
