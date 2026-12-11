class Payment {
    void processPayment(double amount) {
        System.out.println("Processing generic payment of " + amount);
    }
}

class CashPayment extends Payment {
    @Override
    void processPayment(double amount) {
        System.out.println("Collected " + amount + " in cash.");
    }
}

class CardPayment extends Payment {
    @Override
    void processPayment(double amount) {
        System.out.println("Charged " + amount + " to credit/debit card.");
    }
}

public class PaymentSystem {
    public static void main(String[] args) {
        Payment p1 = new CashPayment();
        Payment p2 = new CardPayment();
        p1.processPayment(500);
        p2.processPayment(1200);
    }
}
