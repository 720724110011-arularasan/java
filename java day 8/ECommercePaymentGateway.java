abstract class Payment {
    private final String transactionId;
    protected final double amount;

    Payment(String transactionId, double amount) {
        this.transactionId = transactionId;
        this.amount = amount;
    }

    void validateTransaction() {
        if (transactionId != null && !transactionId.isBlank() && amount > 0) {
            System.out.println("Transaction validation successful.");
        } else {
            System.out.println("Invalid transaction.");
        }
    }

    abstract void processPayment();
}

class CreditCardPayment extends Payment {
    CreditCardPayment(String id, double amount) {
        super(id, amount);
    }

    @Override
    void processPayment() {
        validateTransaction();
        System.out.println("Processing credit card payment of " + amount);
    }
}

class UPIPayment extends Payment {
    UPIPayment(String id, double amount) {
        super(id, amount);
    }

    @Override
    void processPayment() {
        validateTransaction();
        System.out.println("Processing UPI payment of " + amount);
    }
}

class NetBankingPayment extends Payment {
    NetBankingPayment(String id, double amount) {
        super(id, amount);
    }

    @Override
    void processPayment() {
        validateTransaction();
        System.out.println("Processing net banking payment of " + amount);
    }
}

public class ECommercePaymentGateway {
    public static void main(String[] args) {
        Payment[] payments = {
            new CreditCardPayment("TXN101", 2500),
            new UPIPayment("TXN102", 1200),
            new NetBankingPayment("TXN103", 5000)
        };

        for (Payment payment : payments) {
            payment.processPayment();
            System.out.println();
        }
    }
}
