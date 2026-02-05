package Lab2Tasks;

import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char choice;
        double Subtotal = 0;

        do {
            System.out.println("\n--- Welcome to Point of Sales ---");
            System.out.println("Chips 50");
            System.out.println("Hand Wash 200");
            System.out.println("Canned Almonds 125");
            System.out.println("Pickle 145");
            System.out.println("Apple juice 70");
            System.out.println("---------------------------------");

            System.out.print("Enter the item name: ");
            sc.nextLine();
            String items = sc.nextLine();

            System.out.print("Enter the price: ");
            double price = sc.nextDouble();

            Subtotal += price;

            System.out.print("Enter Y/y to continue Shopping or N/n to generate invoice: ");
            choice = sc.next().charAt(0);

        } while (choice == 'y' || choice == 'Y');

        double discount = Subtotal * 0.1;
        double totalBeforeTax = Subtotal - discount;
        double salesTax = 0.05 * totalBeforeTax;
        double Invoicetotal = totalBeforeTax + salesTax;

        System.out.println("\n======[ FINAL INVOICE ]========");
        System.out.println("Subtotal: $" + Subtotal);
        System.out.println("Discount percent: 10%");
        System.out.println("Discount amount: $" + discount);
        System.out.println("Total before tax: $" + totalBeforeTax);
        System.out.println("Sales tax: $" + salesTax);
        System.out.println("Invoice total: $" + Invoicetotal);
    }
}