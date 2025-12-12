package org.example.payment;

public class CashPayment implements ProcessPayment {
    
    @Override
    public boolean processPayment(double amount) {
        System.out.println("Cash payment processed of Rs. " + amount);
        return true;
    }
}
