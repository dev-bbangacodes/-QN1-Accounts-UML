package src.com.bank;

public class CurrentAccount extends Account {
    private double overdraftLimit;
    
    public CurrentAccount(String accountNumber, double initialBalance, 
                          Customer customer, double overdraftLimit) {
        super(accountNumber, initialBalance, customer);
        this.overdraftLimit = overdraftLimit;
    }
    
    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            setBalance(getBalance() + amount);
            System.out.println("Deposited UGX " + amount + " to Current Account");
        } else {
            System.out.println("Invalid deposit amount");
        }
    }
    
    @Override
    public void withdraw(double amount) {
        if (amount > 0 && getBalance() - amount >= -overdraftLimit) {
            setBalance(getBalance() - amount);
            System.out.println("Withdrawn UGX " + amount + " from Current Account");
        } else {
            System.out.println("Withdrawal denied - exceeds overdraft limit of UGX " + overdraftLimit);
        }
    }
    
    public double getOverdraftLimit() {
        return overdraftLimit;
    }
}