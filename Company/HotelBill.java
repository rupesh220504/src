package Company;

import java.util.Scanner;

public class HotelBill {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter the no of pizzas bought:");
        int pizza = scan.nextInt();

        System.out.println("Enter no of puffs bought:");
        int puffs = scan.nextInt();

        System.out.println("Enter the no of cool drinks bought:");
        int cooldrinks = scan.nextInt();

        int total = (pizza * 100) + (puffs * 20) + (cooldrinks * 10);

        System.out.println("Bill Details");

        System.out.println("No of pizzas:" +pizza);
        System.out.println("No of puffs:" +puffs);
        System.out.println("No of cooldrinks:" +cooldrinks);
        System.out.println("Total price=" +total);
    }
}
