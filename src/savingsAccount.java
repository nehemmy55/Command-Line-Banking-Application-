
    public class savingsAccount extends Account {
    double interestRate;
    public savingsAccount(double balance, double interestRate) {
        this.balance = balance;
        this.interestRate = interestRate;
    }

    @Override
    void deposit(double amount){
      balance = balance + amount;
    }
    void withdraw(double amount) throws InsufficientFundsException{
        if (balance >= amount) {
            System.out.println("withdrawal is valid");
        } else  {
            throw new InsufficientFundsException("Withdrawal amount exceeds available balance.");
        }
    };
}
