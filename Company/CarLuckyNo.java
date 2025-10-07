package Company;

import java.util.Scanner;

public class CarLuckyNo {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the Car No:");
        int carNo = scan.nextInt();

        if(carNo < 1000 || carNo > 9999){
            System.out.println(carNo+ " is not a valid car number");
            return;
        }
        int sum = 0, temp  = carNo;
        while (temp > 0){
            sum += temp % 10;
            temp /= 10;
        }
        if(sum % 3 == 0 || sum % 5 == 0 || sum % 7 == 0){
            System.out.println("Lucky Number");
        }else{
            System.out.println(carNo+ " is not a valid car number");
        }

    }
}
