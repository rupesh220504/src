package Company;

import java.util.Scanner;

public class FuelConsumption {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter the no of liters to fill the tank");
        double liters = scan.nextDouble();

        System.out.println("Enter the distance covered");
        double distance = scan.nextDouble();

        if(liters <= 0 || distance <= 0){
            System.out.println("Invalid Input");
            return;
        }
        double litersper100Km = (liters / distance) * 100;

        double miles = distance * 0.6214;
        double gallons = liters * 0.2642;

        double milesPerGallon = miles / gallons;

        System.out.println("Liters/100KM");
        System.out.println(String.format("%.2f",litersper100Km));

        System.out.println("Miles/Gallons");
        System.out.println(String.format("%.2f",milesPerGallon));
    }
}
