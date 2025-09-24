
    public class savingsAccount extends Account {
    double interestRate;

    public savingsAccount(String accountNumber, double balance, Customer owner, double interestRate) {
            super(accountNumber, balance, owner);
            this.interestRate = interestRate;
        }

    @Override
    void deposit(double amount){
      balance = balance + amount;
        addTransaction(new Transaction("DEPOSIT", amount));
    }
        @Override
        void withdraw(double amount) throws InsufficientFundsException {
            if (balance >= amount) {
                balance = balance - amount; // Actually withdraw the money
                addTransaction(new Transaction("WITHDRAWAL", amount));
                System.out.println("Withdrawal successful");
            } else {
                throw new InsufficientFundsException("Withdrawal amount exceeds available balance.");
            }
        }
}
