package com.parkinglot.payment;

public class CashPayment implements Payment {

    @Override
    public boolean pay(double amount) {
        System.out.println("Payment Via Cash of amount " + amount + " Completed ");
        return true;
    }

}
