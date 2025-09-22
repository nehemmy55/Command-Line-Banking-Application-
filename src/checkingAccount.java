 public class checkingAccount extends Account {
    double overdraftLimit;

    public checkingAccount(double balance, double overdraftLimit) {
        this.overdraftLimit = overdraftLimit;
        this.balance = balance;
    }

     @Override
     void deposit(double amount) {
      balance = balance + amount;
     }

     @Override
     void withdraw(double amount) throws InsufficientFundsException{
         if (balance >= amount) {
             System.out.println("withdrawal is valid");
         } else  {
             throw new InsufficientFundsException("Withdrawal amount exceeds available balance.");
         }
     };
 }
