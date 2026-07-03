package src.com.bank;

import java.util.ArrayList;
import java.util.List;

/**
 * Customer Class - Manages customer information and accounts
 */
public class Customer {
    // Fields - these MUST be declared
    private String customerId;
    private String name;
    private String phoneNumber;
    private List<Account> accounts;  // This was probably missing!
    
    // Constructor with 3 parameters
    public Customer(String customerId, String name, String phoneNumber) {
        this.customerId = customerId;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.accounts = new ArrayList<>();  // Initialize the list
    }
    
    // ADD THIS METHOD - it's missing!
    public void addAccount(Account account) {
        accounts.add(account);
        System.out.println("Account added for customer: " + name);
    }
    
    public void removeAccount(Account account) {
        accounts.remove(account);
        System.out.println("Account removed for customer: " + name);
    }
    
    public double totalWorth() {
        double total = 0.0;
        for (Account account : accounts) {
            total += account.getBalance();
        }
        return total;
    }
    
    public List<Account> getAccounts() {
        return accounts;
    }
    
    public String getCustomerId() {
        return customerId;
    }
    
    public String getName() {
        return name;
    }
    
    public String getPhoneNumber() {
        return phoneNumber;
    }
    
    @Override
    public String toString() {
        return "Customer [ID: " + customerId + ", Name: " + name + 
               ", Phone: " + phoneNumber + ", Total Worth: UGX " + 
               String.format("%.2f", totalWorth()) + "]";
    }
}