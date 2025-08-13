import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Account {
    private String accountHolder;
    private double balance;
    private List<String> transactionHistory;

    public Account(String accountHolder, double initialBalance) {
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
        this.transactionHistory = new ArrayList<>();
        transactionHistory.add("Account created for " + accountHolder + " with balance: ₹" + initialBalance);
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactionHistory.add("Deposited: ₹" + amount + " | New Balance: ₹" + balance);
            System.out.println("Deposit successful! Current Balance: ₹" + balance);
        } else {
            System.out.println(" Deposit amount must be greater than zero.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            transactionHistory.add("Withdrawn: ₹" + amount + " | New Balance: ₹" + balance);
            System.out.println(" Withdrawal successful! Current Balance: ₹" + balance);
        } else if (amount > balance) {
            System.out.println(" Insufficient funds!");
        } else {
            System.out.println("Withdrawal amount must be greater than zero.");
        }
    }

    public void checkBalance() {
        System.out.println("Current Balance: ₹" + balance);
    }

    public void showTransactionHistory() {
        System.out.println("\n Transaction History:");
        for (String record : transactionHistory) {
            System.out.println(record);
        }
    }
}


public class BankAccount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Initial Balance: ₹");
        double initialBalance = sc.nextDouble();

        Account account = new Account(name, initialBalance);

        int option;
        do {
            System.out.println("\n *** Bank Menu ***");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Transaction History");
            System.out.println("5. Exit");
            System.out.print("Select your Option: ");
            option = sc.nextInt();

            switch (option) {
                case 1:
                    System.out.print("Enter amount to deposit: ₹");
                    double depositAmount = sc.nextDouble();
                    account.deposit(depositAmount);
                    break;
                case 2:
                    System.out.print("Enter amount to withdraw: ₹");
                    double withdrawAmount = sc.nextDouble();
                    account.withdraw(withdrawAmount);
                    break;
                case 3:
                    account.checkBalance();
                    break;
                case 4:
                    account.showTransactionHistory();
                    break;
                case 5:
                    System.out.println(" Thank you,Have a Great Day...");
                    break;
                default:
                    System.out.println(" Invalid choice! Please try again.");
                    System.out.println(" Please Select the Options between 1-5 ");
            }
        } while (option != 5);

        sc.close();
    }
}

