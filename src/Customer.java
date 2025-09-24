
  public class Customer {
    public String customerId,name,emailAddress;

    public Customer(String customerId, String name, String emailAddress) {
        this.customerId = customerId;
        this.name=name;
        this.emailAddress=emailAddress;
    }
    public String getCustomerId() {return customerId;};
    public  String getName() {return name;};
    public  String getEmailAddress() {return emailAddress;};


}
