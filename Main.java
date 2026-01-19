package bankaccount;

public class Main {

    public static void main(String[] args) {

        // Create an instance of the BankAccount class
        BankAccount account1 = new BankAccount("Elisha Benson", "12345", 500.0);
        account1.printAccountDetails();

        // Test deposit
        account1.deposit(200.0);
        account1.printAccountDetails();

        // Test withdrawal
        account1.withdraw(100.0);
        account1.printAccountDetails();

        // Test invalid withdrawal
        account1.withdraw(700.0); // May trigger overdraft fee
        account1.printAccountDetails();

        // Loop to demonstrate multiple deposits and withdrawals
        for (int i = 1; i <= 3; i++) {
            account1.deposit(50 * i);
            account1.withdraw(20 * i);
            account1.printAccountDetails();
        }

        // While loop: deposit $50 until balance reaches $1000
        while (account1.getBalance() < 1000) {
            account1.deposit(50);
        }

        System.out.println("Balance after while loop: $" + account1.getBalance());

        // Do-while loop: withdraw $100 until balance goes below $500
        do {
            account1.withdraw(100);
        } while (account1.getBalance() >= 500);

        System.out.println("Balance after do-while loop: $" + account1.getBalance());

        // Freeze the account
        account1.freezeAccount();

        // Try to deposit and withdraw after freezing
        account1.deposit(100);
        account1.withdraw(50);

        // Final account details
        account1.printAccountDetails();
    }
}