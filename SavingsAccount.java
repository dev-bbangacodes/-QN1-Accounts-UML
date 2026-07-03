package src.com.bank;

public class SavingsAccount extends Account {
    private double interestRate;
    
    public SavingsAccount(String accountNumber, double initialBalance, 
                          Customer customer, double interestRate) {
        super(accountNumber, initialBalance, customer);
        this.interestRate = interestRate;
    }
    
    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            setBalance(getBalance() + amount);
            System.out.println("Deposited UGX " + amount + " to Savings Account");
        } else {
            System.out.println("Invalid deposit amount");
        }
    }
    
    @Override
    public void withdraw(double amount) {
        if (amount > 0 && getBalance() - amount >= 0) {
            setBalance(getBalance() - amount);
            System.out.println("Withdrawn UGX " + amount + " from Savings Account");
        } else {
            System.out.println("Withdrawal denied - insufficient balance");
        }
    }
    
    public void addInterest() {
        double interest = getBalance() * (interestRate / 100);
        setBalance(getBalance() + interest);
        System.out.println("Interest of UGX " + String.format("%.2f", interest) + 
                          " added at " + interestRate + "% rate");
    }
    
    public double getInterestRate() {
        return interestRate;
    }
}