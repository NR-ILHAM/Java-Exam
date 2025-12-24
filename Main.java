
class BankAccount {

    
    private String accountNumber;
    private double balance;

    
    public void setAccountNumber(String accNo) {
        accountNumber = accNo;
    }

    
    public void setBalance(double amount) {
        if (amount >= 0) {
            balance = amount;
        } else {
            System.out.println("Invalid initial balance!");
        }
    }

    
    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit Amount: " + amount);
            System.out.println("New Balance after deposit: " + balance);
        } 
    }

    
    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Error: Insufficient Balance, withdraw possible na");
        } else if (amount <= 0) {
            System.out.println("Error: Withdrawal amount must be positive.");
        } else {
            balance -= amount;
            System.out.println("Withdraw Amount: " + amount);
            System.out.println("New Balance after withdraw: " + balance);
        }
    }

    public void displayAccountInfo() {
        System.out.println("\n--- Account Info ---");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Current Balance: " + balance);
        System.out.println("--------------------");
    }
}

// Main class
public class Main {
    public static void main(String[] args) {

        BankAccount acc = new BankAccount();

        
        acc.setAccountNumber("Nafis2932");
        acc.setBalance(1000.0);
       acc.displayAccountInfo();

        
        acc.deposit(500.0);
         acc.deposit(500.0);
            acc.withdraw(300.0);
          acc.deposit(500.0);

        
        acc.withdraw(-300.0);
           acc.withdraw(1300.0);
           
       
        acc.withdraw(1500.0);

      
        acc.displayAccountInfo();
    }
}
