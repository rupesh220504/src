package hotelBill;

import java.util.Scanner;

public class HotelBill {

    public static void main(String[] args) {

        int  cho,bill,plates;

        Scanner scan = new Scanner(System.in);

        System.out.println("1.Dosa\n2.Idli\n3.Poha\n");
        cho = scan.nextInt();

        switch(cho)
        {
            case 1:
                System.out.println("Enter No of Dosa plates");
                plates = scan.nextInt();
                bill= plates * 100;
                System.out.println("Bill is Rs : " +bill);

                break;
            case 2:
                System.out.println("Enter No of Idli plates");
                plates = scan.nextInt();
                bill= plates * 60;
                System.out.println("Bill is Rs : " +bill);

                break;
            case 3:
                System.out.println("Enter No of Poha plates");
                plates = scan.nextInt();
                bill= plates * 40;
                System.out.println("Bill is Rs : " +bill);
                break;
            default:
                System.out.println("Invalid Choice");
                break;

        }

    }
}
