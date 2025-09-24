//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
  public class Main {

    public static void main(String[] args) {
        Bank bank = new Bank();
        Customer customer1 = new Customer("001", "travis", "travis@email.com");
        bank.addCustomer(customer1);
        String savingsAccountNum = bank.openAccount(customer1, "savingsAccount");
        System.out.println("Savings Account: " + savingsAccountNum);
        bank.executeDeposit(savingsAccountNum, 1000.0);
        bank.getAccount(savingsAccountNum).printStatement();
    }};