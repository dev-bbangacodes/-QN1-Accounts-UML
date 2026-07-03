package src.com.bank;

public class BankTest {
    public static void main(String[] args) {
        // Create customer with 3 parameters
        Customer john = new Customer("C001", "John Doe", "0777123456");
        
        // Create savings account - with ALL required parameters
        SavingsAccount savings = new SavingsAccount("SAV001", 1000.0, john, 5.0);
        john.addAccount(savings);
        
        // Create current account - with ALL required parameters
        CurrentAccount current = new CurrentAccount("CUR001", 2000.0, john, 1000.0);
        john.addAccount(current);
        
        // Test savings account
        System.out.println("=== SAVINGS ACCOUNT ===");
        System.out.println(savings.generateStatement());
        savings.deposit(500.0);
        savings.withdraw(200.0);
        savings.withdraw(1500.0); // Should fail
        savings.addInterest();
        System.out.println(savings.generateStatement());
        
        // Test current account
        System.out.println("\n=== CURRENT ACCOUNT ===");
        System.out.println(current.generateStatement());
        current.deposit(300.0);
        current.withdraw(2500.0); // Should work (within overdraft)
        current.withdraw(1000.0); // Should fail (exceeds overdraft)
        System.out.println(current.generateStatement());
        
        // Test total worth
        System.out.println("\n=== CUSTOMER SUMMARY ===");
        System.out.println(john);
    }
}