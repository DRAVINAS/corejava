package com.goshopping.application;

import com.goshopping.framework.NormalAcc;

public class GSNormalAcc extends NormalAcc {
    public GSNormalAcc(int accNo, String accNm, float charges, float deliveryCharges) {
        super(accNo, accNm, charges, deliveryCharges);
    }

    @Override
    public void bookProduct(float amount) {
        System.out.println("Normal account booked product worth ₹" + amount + " with delivery charges ₹" + getDeliveryCharges());
    }

    @Override
    public String toString() {
        return super.toString();
    }
}