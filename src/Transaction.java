  import java.time.LocalDateTime;

   public class Transaction {
        LocalDateTime  timestamp = LocalDateTime.now();
        String type;
        double amount;

       public LocalDateTime getTimestamp() {
           return timestamp;
       }
   }
