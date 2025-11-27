package com.goshopping.test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import com.goshopping.application.GSPrimeAcc;

class GSPrimeAccTest {

    @Test
    void testBookProduct() {
        GSPrimeAcc prime = new GSPrimeAcc(101, "Dravina", 5000.0f, true);
        prime.bookProduct(1200.0f);
        // No assertion needed if just printing, but you can verify state if applicable
    }

    @Test
    void testToString() {
        GSPrimeAcc prime = new GSPrimeAcc(101, "Dravina", 5000.0f, true);
        String expected = "Account No: 101, Name: Dravina, Charges: 5000.0, Prime: true, Delivery Charges: 0.0";
        assertEquals(expected, prime.toString());
    }
}