import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

   public abstract class Account {
    String accountNumber;
    double balance;
    Customer owner;

    public Account(String accountNumber, double balance, Customer owner) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.owner = owner;
    }


       public String getAccountNumber() {return accountNumber;};
    public double getBalance() {
        return balance;
    };
    public Customer getOwner() {return owner;};


    void deposit(double amount){
        balance = balance + amount;
        addTransaction(new Transaction("DEPOSIT", amount));
    };

    abstract void withdraw(double amount) throws InsufficientFundsException;

    private List<Transaction> transactions = new ArrayList<>();

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public void addTransaction( Transaction transaction){
        transactions.add(transaction);
    }

    public void  printStatement(){
        for  (Transaction transaction : transactions) {
            System.out.printf("== %s |  %s == | %s | %.2f%n",transaction.getTimestamp(),transaction.type,owner,transaction.amount);
    }
        System.out.println("========================");
}}
