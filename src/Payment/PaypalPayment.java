package Payment;

import contrats.Payment;

import java.time.LocalDateTime;

public class PaypalPayment implements Payment {
    @Override
    public Double deposit() {
        System.out.println("depot par paypal");
        return 200.0;
    }

    @Override
    public Double withdraw() {
        System.out.println("Retrait par paypal");
        return 200.0;
    }

    @Override
    public Double getBalance() {
        return 0.0;
    }

    @Override
    public LocalDateTime dateOfOperation() {
        return null;
    }
}
