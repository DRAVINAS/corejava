package com.goshopping.framework;

public abstract class ShopAcc {
    private int accNo;
    private String accNm;
    private float charges;

    public ShopAcc(int accNo, String accNm, float charges) {
        this.accNo = accNo;
        this.accNm = accNm;
        this.charges = charges;
    }

    public String getAccNm() {
        return accNm;
    }

    public void setAccNm(String accNm) {
        this.accNm = accNm;
    }

    public int getAccNo() {
        return accNo;
    }

    public float getCharges() {
        return charges;
    }

    public abstract void bookProduct(float amount);

    public void items(float amount) {
        System.out.println("Items booked for amount: " + amount);
    }

    @Override
    public String toString() {
        return "Account No: " + accNo + ", Name: " + accNm + ", Charges: " + charges;
    }
}