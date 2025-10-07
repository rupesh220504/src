package Company;

import java.util.Scanner;

public class TheaterBill {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter the no of tickets: ");
        int tickets = scan.nextInt();
        if(tickets < 5 || tickets > 40){
            System.out.println("Minimum of 5 and Maximum of 40 Tickets");
            return;
        }
        System.out.print("Do you want Refreshment (y/n):");
        char refreshment = scan.next().charAt(0);

        System.out.print("Do you have coupon code (y/n):");
        char coupon = scan.next().charAt(0);

        System.out.print("Enter the circle (k/q):");
        char circle =scan.next().charAt(0);

        double costPerTicket = 0;

        if(circle == 'k' || circle == 'K'){
            costPerTicket = 75;
        } else if (circle == 'q' || circle == 'Q') {
            costPerTicket = 150;
        }else{
            System.out.println("Invalid Input");
            return;
        }
        double totalCost = costPerTicket * tickets;

        if(tickets > 20){
            totalCost = totalCost - (totalCost * 0.10);
        }

        if(coupon == 'y' || coupon == 'Y'){
            totalCost = totalCost - (totalCost * 0.02);
        }

        if(refreshment == 'y' || refreshment == 'Y'){
            totalCost += tickets * 50;
        }
        System.out.printf("Ticket cost:%.2f", totalCost);
        scan.close();
    }
}
