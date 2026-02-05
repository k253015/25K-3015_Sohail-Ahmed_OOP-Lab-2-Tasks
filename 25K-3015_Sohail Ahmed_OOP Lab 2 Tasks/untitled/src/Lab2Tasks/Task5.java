package Lab2Tasks;
import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=====[ Welcome to Bank of Pakistan ]=====");
        System.out.print("Enter Username: ");
        String username = sc.next();
        System.out.print("Enter Password: ");
        int password = sc.nextInt();

        if (username.equals("admin") && password == 1234) { // Let username = admin and password = 1234.
            double balance = 5000.0; // Let Balance equals to 5000.
            char continueChoice;

            System.out.println("Successfully Logged In!");

            do {
                System.out.println("\n=====[ Main Menu ]=====");
                System.out.println("1. Deposit Money");
                System.out.println("2. Withdraw Amount");
                System.out.println("3. Account Status");
                System.out.print("Select your choice: ");
                int select = sc.nextInt();

                switch (select) {
                    case 1:
                        System.out.print("Enter deposit amount: ");
                        double deposit = sc.nextDouble();
                        balance += deposit;
                        System.out.println("Amount Deposited. Current Balance: " + balance);
                        break;

                    case 2:
                        System.out.print("Enter withdrawal amount: ");
                        double withdraw = sc.nextDouble();
                        if (withdraw <= balance) {
                            balance -= withdraw;
                            System.out.println("Amount Withdrawn. Current Balance: " + balance);
                        } else {
                            System.out.println("Insufficient Balance!");
                        }
                        break;

                    case 3:
                        System.out.println("Account Holder: " + username);
                        System.out.println("Current Balance: " + balance);
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

                System.out.print("\nDo you want to continue? [y/Y]: ");
                continueChoice = sc.next().charAt(0);

            } while (continueChoice == 'y' || continueChoice == 'Y');

        } else {
            System.out.println("Invalid Username or Password!");
        }
    }
}
