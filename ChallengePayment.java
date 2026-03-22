import java.util.Scanner;

abstract class Payment {
    private String transactionId;
    private double amount;

    public Payment(String transactionId, double amount) {
        this.transactionId = transactionId;
        this.amount = amount;
    }

    public String getTransactionId() { return transactionId; }
    public double getAmount() { return amount; }
    public abstract void processPayment();
}

class CreditCardPayment extends Payment {
    public CreditCardPayment(String id, double amt) { super(id, amt); }
    @Override
    public void processPayment() {
        double total = getAmount() * 1.02;
        System.out.println("\n[SYSTEM]: Validating Credit Card...");
        System.out.println("[SYSTEM]: Applying 2% Convenience Fee...");
        System.out.println("------------------------------------------");
        System.out.println("TRANSACTION SUCCESSFUL");
        System.out.println("Transaction ID : " + getTransactionId());
        System.out.println("Final Total    : $" + total);
        System.out.println("------------------------------------------");
    }
}

class UPIPayment extends Payment {
    public UPIPayment(String id, double amt) { super(id, amt); }
    @Override
    public void processPayment() {
        System.out.println("\n[SYSTEM]: Verifying UPI ID...");
        System.out.println("------------------------------------------");
        System.out.println("TRANSACTION SUCCESSFUL");
        System.out.println("Transaction ID : " + getTransactionId());
        System.out.println("Final Total    : $" + getAmount());
        System.out.println("------------------------------------------");
    }
}

public class ChallengePayment {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("=== DIGITAL WALLET TERMINAL ===");
        System.out.print("Enter Transaction ID: ");
        String id = sc.nextLine();
        
        System.out.print("Enter Amount to Pay: ");
        double amt = sc.nextDouble();
        
        System.out.println("\nSelect Payment Method:");
        System.out.println("1 -> Credit Card (2% fee)");
        System.out.println("2 -> UPI (No fee)");
        System.out.print("Selection: ");
        int choice = sc.nextInt();
        
        Payment p;
        if (choice == 1) {
            p = new CreditCardPayment(id, amt);
        } else {
            p = new UPIPayment(id, amt);
        }
        
        // This triggers the polymorphic method
        p.processPayment();
        
        System.out.println("\nPress Enter to exit...");
        sc.nextLine(); // Catch the leftover newline
        sc.nextLine(); // Wait for user to hit enter
        sc.close();
    }
}