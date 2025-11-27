package com.goshopping.test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import com.goshopping.application.*;
import com.goshopping.framework.*;

class GSShopFactoryTest {

    @Test
    void testGetNewPrimeAcc() {
        ShopFactory factory = new GSShopFactory();
        PrimeAcc prime = factory.getNewPrimeAcc(201, "Alice", 4000.0f, true);
        assertNotNull(prime);
        assertEquals("Alice", prime.getAccNm());
    }

    @Test
    void testGetNewNormalAcc() {
        ShopFactory factory = new GSShopFactory();
        NormalAcc normal = factory.getNewNormalAcc(202, "Bob", 2500.0f, 100.0f);
        assertNotNull(normal);
        assertEquals("Bob", normal.getAccNm());
    }
}