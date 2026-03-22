abstract class Payment {
    private String transactionId;
    private double amount;

    public Payment(String transactionId, double amount){
        this.transactionId = transactionId;
        this.amount = amount;
    }

    public String getTransactionId() {  return transactionId;}
    public double getAmount() { return amount;}

    public abstract void processPayment();
}

class CreditCardPayment extends Payment{
    public CreditCardPayment(String id, double amt) { super(id, amt);}

    @Override
    public void processPayment(){
        double total=getAmount()*1.02;
        System.out.println("CC "+getTransactionId() + "processed. Total: $" +total);

    }

}

class UPIPayment extends Payment {
    // Changed 'idd' to 'id' to match the super call
    public UPIPayment(String id, double amt) { 
        super(id, amt); 
    }

    @Override
    public void processPayment() {
        // Fixed "Toatl" to "Total"
        System.out.println("UPI " + getTransactionId() + " processed. Total: $" + getAmount());
    }
}
// Add this class to your existing file
public class PaymentSystem {
    public static void main(String[] args) {
        
        // TC 1: Credit Card Processing
        Payment cc = new CreditCardPayment("TXN001", 1000.0);
        
        // TC 2: UPI Processing
        Payment upi = new UPIPayment("TXN002", 1000.0);

        // TC 3: Polymorphic Array & Loop
        Payment[] payments = {cc, upi};
        double totalProcessed = 0;

        System.out.println("--- Starting Transaction Processing ---");
        
        for (Payment p : payments) {
            p.processPayment();
            // Note: We use a specific logic here to calculate the sum for the test case
            if (p instanceof CreditCardPayment) {
                totalProcessed += p.getAmount() * 1.02;
            } else {
                totalProcessed += p.getAmount();
            }
        }

        System.out.println("---------------------------------------");
        System.out.println("Total Amount Processed: $" + totalProcessed);
    }
}