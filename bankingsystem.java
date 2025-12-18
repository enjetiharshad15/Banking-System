// Abstract class (Abstraction)
abstract class Account {
    private String accountNumber;
    private String holderName;
    protected double balance; // protected so subclasses can access

    public Account(String accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    // Encapsulation: getters
    public String getAccountNumber() { return accountNumber; }
    public String getHolderName() { return holderName; }
    public double getBalance() { return balance; }

    // Common methods
    public void deposit(double amount) {
        balance += amount;
        System.out.println(holderName + " deposited " + amount + ". New balance: " + balance);
    }

    // Abstract method (must be implemented by subclasses)
    public abstract void withdraw(double amount);

    // Polymorphism: toString overridden in subclasses
    @Override
    public String toString() {
        return "Account{" +
                "Number='" + accountNumber + '\'' +
                ", Holder='" + holderName + '\'' +
                ", Balance=" + balance +
                '}';
    }
}

// Inheritance: SavingsAccount extends Account
class SavingsAccount extends Account {
    private double interestRate;

    public SavingsAccount(String accountNumber, String holderName, double balance, double interestRate) {
        super(accountNumber, holderName, balance);
        this.interestRate = interestRate;
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println(getHolderName() + " withdrew " + amount + ". New balance: " + balance);
        } else {
            System.out.println("Insufficient funds in Savings Account!");
        }
    }

    public void addInterest() {
        double interest = balance * interestRate;
        balance += interest;
        System.out.println("Interest added: " + interest + ". New balance: " + balance);
    }

    @Override
    public String toString() {
        return "SavingsAccount{" +
                "Holder='" + getHolderName() + '\'' +
                ", Balance=" + balance +
                ", InterestRate=" + interestRate +
                '}';
    }
}

// Inheritance + Polymorphism: CheckingAccount extends Account
class CheckingAccount extends Account {
    private double overdraftLimit;

    public CheckingAccount(String accountNumber, String holderName, double balance, double overdraftLimit) {
        super(accountNumber, holderName, balance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= balance + overdraftLimit) {
            balance -= amount;
            System.out.println(getHolderName() + " withdrew " + amount + ". New balance: " + balance);
        } else {
            System.out.println("Overdraft limit exceeded!");
        }
    }

    @Override
    public String toString() {
        return "CheckingAccount{" +
                "Holder='" + getHolderName() + '\'' +
                ", Balance=" + balance +
                ", OverdraftLimit=" + overdraftLimit +
                '}';
    }
}

// Main class to test the system
public class BankingSystem {
    public static void main(String[] args) {
        // Create accounts
        SavingsAccount sa = new SavingsAccount("SA1001", "Alice", 1000, 0.05);
        CheckingAccount ca = new CheckingAccount("CA2001", "Bob", 500, 200);

        // Display accounts
        System.out.println(sa);
        System.out.println(ca);

        // Perform transactions
        sa.deposit(200);
        sa.withdraw(300);
        sa.addInterest();

        ca.deposit(100);
        ca.withdraw(600); // within overdraft
        ca.withdraw(200); // exceeds overdraft

        // Final balances
        System.out.println("Final State:");
        System.out.println(sa);
        System.out.println(ca);
    }
}
