package com.parkinglot.payment;

public class UpiPayment implements Payment {

    @Override
    public boolean pay(double amount) {
        System.out.println("Payment Via UPI of amount " + amount + " Completed ");
        return true;
    }

}
