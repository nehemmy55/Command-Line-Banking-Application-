import java.util.HashMap;
    import java.util.Map;

public class Bank {

    private Map<String, Account> accounts;
    private Map<String, Customer> customers;
    private int accountCounter = 1000;
    public Bank() {
        accounts = new HashMap<>();
        customers = new HashMap<>();
    }

    public Map<String, Account> getAccounts() {
        return accounts;
    };
    public Map<String, Customer> getCustomers() {
        return customers;
    };

    public void addCustomer(Customer customer) {
        customers.put(customer.getCustomerId(), customer);
    }


    public String openAccount(Customer customer, String accountType) {
        String accountNumber = "ACC" + (++accountCounter);
        Account account = null;

        if (accountType.equals("savingsAccount")) {
            account = new savingsAccount(accountNumber, 0.0, customer, 0.02);
        } else if (accountType.equals("checkingAccount")) {
            account = new checkingAccount(accountNumber, 0.0, customer, 100.0);
        } else {
            System.out.println("Invalid account type");
            return null;
        }

        accounts.put(accountNumber, account);
        return accountNumber;
    }

    public Account getAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }


    public void executeWithdrawal(String accountNumber, double amount) {
        Account account = accounts.get(accountNumber);
        if (account != null) { // Fixed the logic
            try {
                account.withdraw(amount);
            } catch (InsufficientFundsException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } else {
            System.out.println("Account not found");
        }
    }

    public void executeDeposit(String accountNumber, double amount) {
        Account account = accounts.get(accountNumber);
        if (account != null) {
            account.deposit(amount);
        } else {
            System.out.println("Account not found");
        }
    }}