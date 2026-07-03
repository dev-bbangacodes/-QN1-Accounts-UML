package src.com.bank;

public abstract class Account implements Statement {
    private String accountNumber;
    private double balance;
    protected Customer customer;
    
    public Account(String accountNumber, double initialBalance, Customer customer) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
        this.customer = customer;
    }
    
    public String getAccountNumber() {
        return accountNumber;
    }
    
    public double getBalance() {
        return balance;
    }
    
    protected void setBalance(double balance) {
        this.balance = balance;
    }
    
    public Customer getCustomer() {
        return customer;
    }
    
    @Override
    public String generateStatement() {
        return "Account: " + accountNumber + ", Balance: UGX " + String.format("%.2f", balance);
    }
    
    public abstract void deposit(double amount);
    public abstract void withdraw(double amount);
}