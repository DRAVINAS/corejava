package com.goshopping.test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import com.goshopping.application.GSNormalAcc;

class GSNormalAccTest {

    @Test
    void testBookProduct() {
        GSNormalAcc normal = new GSNormalAcc(102, "Ravi", 3000.0f, 150.0f);
        normal.bookProduct(800.0f);
    }

    @Test
    void testToString() {
        GSNormalAcc normal = new GSNormalAcc(102, "Ravi", 3000.0f, 150.0f);
        String expected = "Account No: 102, Name: Ravi, Charges: 3000.0, Delivery Charges: 150.0";
        assertEquals(expected, normal.toString());
    }
}