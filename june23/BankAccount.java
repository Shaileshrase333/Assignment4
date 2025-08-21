package Assignment4.june23;

public class BankAccount {
    double balance;

    // Constructor to set initial balance
    public BankAccount() {
        balance = 0.0;
    }

    // Deposit cash
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Cash deposited: ₹" + amount);
    }

    // Deposit via cheque
    public void deposit(String chequeNumber, double amount) {
        balance += amount;
        System.out.println("Cheque deposited (Cheque No: " + chequeNumber + "): ₹" + amount);
    }

    // Deposit via online transfer
    public void deposit(String accountNumber, String ifscCode, double amount) {
        balance += amount;
        System.out.println("Online transfer from A/C " + accountNumber + " (IFSC: " + ifscCode + "): ₹" + amount);
    }

    // Display current balance
    public void showBalance() {
        System.out.println("Current Balance: ₹" + balance);
    }
}
