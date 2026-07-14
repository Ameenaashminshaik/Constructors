package bankAccountManagementSystem;

public class BankProcessor {
    public static void main(String[] args) {
        BankAccount account = new BankAccount(1001, "Alice", 1000.0);

        System.out.println("Account Number: " + account.getAccountNumber());
        System.out.println("Account Holder: " + account.getAccountHolder());
        System.out.println("Initial Balance: $" + account.getBalance());

        System.out.println("\nDepositing $500.0...");
        account.deposit(500.0);
        System.out.println("Updated Balance: $" + account.getBalance());

        System.out.println("\nWithdrawing $200.0...");
        account.withdraw(200.0);
        System.out.println("Updated Balance: $" + account.getBalance());

        System.out.println("\nWithdrawing $2000.0...");
        account.withdraw(2000.0);
        System.out.println("Updated Balance: $" + account.getBalance());
    }
}
