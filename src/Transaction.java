  import java.time.LocalDateTime;

   public class Transaction {
        LocalDateTime  timestamp;
        String type;
        double amount;

       public Transaction(String type, double amount) {
           this.timestamp = LocalDateTime.now();
           this.type = type;
           this.amount = amount;
       };
       public LocalDateTime getTimestamp() {
           return timestamp;
       };

   }
