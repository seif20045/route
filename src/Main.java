import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int pin = 1234, attempts = 0, userPin, choice;

        double balance = 2500.75, deposit;


        while (attempts < 3) {
            System.out.print("Enter your PIN:");
            userPin = input.nextInt();
            if (userPin == pin) {
                System.out.println("Login successful");
                break;
            } else {
                attempts++;
                System.out.println("Wrong PIN");
            }

        }
        if (attempts >= 3) {
            System.out.println("Your account has been locked.");
        } else {

            do {

                System.out.println("\n========= ATM =========");
                System.out.println("1. Check Balance");
                System.out.println("2. Deposit");
                System.out.println("3. Withdraw");
                System.out.println("4. Show Account Status");
                System.out.println("5. Exit");
                System.out.println("=======================");

                System.out.print("Enter your choice: ");
                choice = input.nextInt();

                switch (choice) {
                    case 1:
                        System.out.println("Your balance is: " + balance);
                        break;

                    case 2:
                        System.out.println("Enter deposit :");
                        deposit = input.nextDouble();
                        if (deposit > 0) {
                            balance += deposit;
                            System.out.println("Deposit successful!");
                            System.out.println("New balance: " + balance);
                        } else {
                            System.out.println("Invalid amount.");
                        }
                        break;

                    case 3:
                        System.out.print("Enter withdraw amount: ");
                        double withdraw = input.nextDouble();

                        if (withdraw > 0 && withdraw <= balance) {
                            balance -= withdraw;
                            System.out.println("Withdraw successful!");
                            System.out.println("New balance: " + balance);
                        } else if (withdraw > balance) {
                            System.out.println("Insufficient balance.");
                        } else {
                            System.out.println("Invalid amount.");
                        }
                        break;

                    case 4:
                        if (balance >= 5000) {
                            System.out.println("VIP Customer");
                        } else if (balance >= 1000) {
                            System.out.println("Regular Customer");

                        } else {
                            System.out.println("Low Balance");
                        }
                        break;


                    case 5:
                        System.out.println("Thank you for using our ATM");
                        break;

                    default:
                        System.out.println("Invalid option.");

                }
            } while (choice < 5);

        }
        input.close();

    }

}