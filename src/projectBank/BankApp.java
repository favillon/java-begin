package projectBank;

import java.util.Scanner;

public class BankApp {
    private BankAccount account;
    private Scanner scanner;

    public BankApp(BankAccount account) {
        this.account = account;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        int option;
        do {
            displayMenu();
            option = getUserOption();
            processOption(option);
        } while (option != 4);
    }

    public void displayMenu() {
        System.out.println("Welcome to the Bank App");
        System.out.println("1. Deposit");
        System.out.println("2. Withdraw");
        System.out.println("3. Display Balance");
        System.out.println("4. Exit");
    }

    public int getUserOption() {
        return scanner.nextInt();
    }

    private void handleDeposit() {
        System.out.println("Enter amount to deposit: ");
        double depositAmount = scanner.nextDouble();
        account.deposit(depositAmount);
    }

    private void handleWithdrawal() {
        System.out.println("Enter amount to withdraw: ");
        double withdrawAmount = scanner.nextDouble();
        account.withdraw(withdrawAmount);
    }

    private void processOption(int option) {
        switch (option) {
            case 1:
                handleDeposit();
                break;
            case 2:
                handleWithdrawal();
                break;
            case 3:
                account.displayBalance();
                break;
            case 4:
                System.out.println("Exiting the application. Goodbye!");
            default:
                System.out.println("Invalid option!");
        }
    }
}
