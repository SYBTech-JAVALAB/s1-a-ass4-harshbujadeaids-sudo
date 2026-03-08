import java.util.Scanner;


abstract class bank_account {

    double balance;

    bank_account(double balance) {
        this.balance = balance;
    }

    abstract void deposit(double amount);
    abstract void withdraw(double amount);

    void displayBalance() {
        System.out.println("Current Balance: " + balance);
    }
}


class savings_account extends bank_account {

    savings_account(double balance) {
        super(balance);
    }

    void deposit(double amount) {
        balance += amount;
        System.out.println("Amount Deposited: " + amount);
    }

    void withdraw(double amount) {
        if (balance - amount < 1000) {
            System.out.println("Withdrawal denied! Minimum balance of 1000 required.");
        } else {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        }
    }
}

class current_account extends bank_account {

    current_account(double balance) {
        super(balance);
    }

    void deposit(double amount) {
        balance += amount;
        System.out.println("Amount Deposited: " + amount);
    }

    void withdraw(double amount) {
        if (balance - amount < -5000) {
            System.out.println("Withdrawal denied! Overdraft limit reached.");
        } else {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        }
    }
}


public class assign4 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Select Account Type:");
        System.out.println("1. Savings Account");
        System.out.println("2. Current Account");
        int choice = sc.nextInt();

        System.out.print("Enter initial balance: ");
        double balance = sc.nextDouble();

        bank_account acc;

        if (choice == 1)
            acc = new savings_account(balance);
        else
            acc = new current_account(balance);

        int option;
        do {
            System.out.println("\n1.Deposit  2.Withdraw  3.Display Balance  0.Exit");
            option = sc.nextInt();

            switch (option) {

                case 1:
                    System.out.print("Enter amount: ");
                    acc.deposit(sc.nextDouble());
                    break;

                case 2:
                    System.out.print("Enter amount: ");
                    acc.withdraw(sc.nextDouble());
                    break;

                case 3:
                    acc.displayBalance();
                    break;

                case 0:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (option != 0);

        sc.close();
    }
}