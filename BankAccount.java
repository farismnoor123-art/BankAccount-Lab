package bankaccount;

public class BankAccount {

    // Instance variables
    private String accountHolder;
    private double balance;
    private String accountNumber;

    // Protected variable
    protected String accountStatus; // Active or Frozen

    // Constructor
    public BankAccount(String accountHolder, String accountNumber, double initialDeposit) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = initialDeposit;
        this.accountStatus = "Active";
    }

    // Getter for accountHolder
    public String getAccountHolder() {
        return accountHolder;
    }

    // Getter for balance
    public double getBalance() {
        return balance;
    }

    // Method to deposit money
    public void deposit(double amount) {
        if (!accountStatus.equals("Active")) {
            System.out.println("Account is frozen. Cannot deposit.");
            return;
        }

        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: $" + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Method to withdraw money with limit and overdraft fee
    public void withdraw(double amount) {
        if (!accountStatus.equals("Active")) {
            System.out.println("Account is frozen. Cannot withdraw.");
            return;
        }

        if (amount > 1000) {
            System.out.println("Withdrawal limit exceeded. Max is $1000 per transaction.");
        } else if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else {
            balance -= amount;
            System.out.println("Withdrew: $" + amount);

            // Overdraft fee if balance goes below 0
            if (balance < 0) {
                balance -= 10;
                System.out.println("Overdraft fee charged: $10");
            }
        }
    }

    // Freeze account method
    public void freezeAccount() {
        accountStatus = "Frozen";
        System.out.println("Account has been frozen.");
    }

    // Print account details
    public void printAccountDetails() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Status: " + accountStatus);
        System.out.println("Current Balance: $" + balance);
    }
}