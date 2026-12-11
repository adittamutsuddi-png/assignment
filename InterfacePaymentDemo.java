interface PaymentGateway {
    void pay(double amount);
}

class CreditCard implements PaymentGateway {
    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " via Credit Card.");
    }
}

class MobileBanking implements PaymentGateway {
    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " via Mobile Banking.");
    }
}

public class InterfacePaymentDemo {
    public static void main(String[] args) {
        PaymentGateway card = new CreditCard();
        PaymentGateway mobile = new MobileBanking();

        card.pay(2500);
        mobile.pay(1500);
    }
}
