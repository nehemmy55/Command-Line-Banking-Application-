 public class checkingAccount extends Account {
    double overdraftLimit;

     public checkingAccount(String accountNumber, double balance, Customer owner, double overdraftLimit) {
         super(accountNumber, balance, owner);
         this.overdraftLimit = overdraftLimit;
     }

     @Override
     void deposit(double amount) {
      balance = balance + amount;
     }

     @Override
     void withdraw(double amount) throws InsufficientFundsException {
         // Check if withdrawal is within overdraft limit
         if ((balance + overdraftLimit) >= amount) {
             balance = balance - amount; // Actually withdraw the money
             addTransaction(new Transaction("WITHDRAWAL", amount));
             System.out.println("Withdrawal successful");
         } else {
             throw new InsufficientFundsException("Withdrawal amount exceeds available balance and overdraft limit.");
         }
     }
 }
