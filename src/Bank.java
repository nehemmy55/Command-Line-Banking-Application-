    import java.util.HashMap;
    import java.util.Map;

  public class Bank {

    private Map<Customer, Account> accounts = new HashMap<>();
    public Map<Customer, Account> getAccounts() {
        return accounts;
    }
    public void  openAccount(Customer customer, String accountType){
    if (accountType == "savingsAccount"){

     accounts.put(customer, (Account) accounts);
    } else if (accountType == "checkingAccount") {
        accounts.put(customer,( Account) accounts);
    }
    };
    public void getAccount(String accountNumber){
        
    }
    public void executeWithdrawal(String accountNumber, double amount){
            Account account = accounts.get(accountNumber);
            if (account == null) {
                try {
                    account.withdraw(amount);
                } catch (InsufficientFundsException e) {
                    throw new RuntimeException(e.getMessage());
                }
            }
    }}
