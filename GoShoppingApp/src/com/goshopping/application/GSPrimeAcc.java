package com.goshopping.application;

import com.goshopping.framework.PrimeAcc;

public class GSPrimeAcc extends PrimeAcc {
    private static final float Charges = 0.0f;

    public GSPrimeAcc(int accNo, String accNm, float charges, boolean isPrime) {
        super(accNo, accNm, charges, isPrime);
    }

    @Override
    public void bookProduct(float amount) {
        System.out.println("Prime account booked product worth ₹" + amount + " with no delivery charges.");
    }

    @Override
    public String toString() {
        return super.toString();
    }
}