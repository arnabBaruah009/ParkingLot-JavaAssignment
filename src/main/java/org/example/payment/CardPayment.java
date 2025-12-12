package org.example.payment;

public class CardPayment implements ProcessPayment {

    @Override
    public boolean processPayment(double amount) {
        System.out.println("Card payment processed of Rs. " + amount);
        return true;
    }
}
