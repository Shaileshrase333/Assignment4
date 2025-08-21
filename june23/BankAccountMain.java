package Assignment4.june23;

public class BankAccountMain {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();

        account.deposit(5000); // Cash
        account.deposit("CHQ12345", 10000); // Cheque
        account.deposit("123454556780", "SBIN00012344", 22000); // Online

        account.showBalance(); // Show final balance
    }
}

