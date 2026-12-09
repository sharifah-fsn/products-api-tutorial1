package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DigitalProductTest {

    @Test
    void shouldUpdatePriceWhenValid(){
        DigitalProduct ebook = new DigitalProduct(1L, "E-book", 9.99, "/dl/1", 4.2);

        ebook.setPrice(7.49);
        assertEquals(7.49,ebook.getPrice(),0.001);
    }

    @Test
    void shouldRejectNegativePrice(){
        DigitalProduct ebook = new DigitalProduct(1L, "E-book", 9.99, "/dl/1", 4.2);

        assertThrows(IllegalArgumentException.class,
                () -> ebook.setPrice(-0.01));
    }

    @Test
    void shouldApplyDiscountWhenRateIsOrdinary(){
        DigitalProduct ebook = new DigitalProduct(1L,"E-book",9.99,"/download1/1",3.5);
        ebook.applyDiscount(0.10);

        assertEquals(8.991,ebook.getDiscountedPrice(),0.001);
    }

    @Test
    void shouldAcceptMaxRate(){
        DigitalProduct ebook = new DigitalProduct(1L,"E-book",9.99,"/download1/1",3.5);
        ebook.applyDiscount(0.20);

        assertEquals(7.992,ebook.getDiscountedPrice(),0.001);
    }

    @Test
    void shouldAcceptZeroRate(){
        DigitalProduct ebook = new DigitalProduct(1L,"E-book",9.99,"/download1/1",3.5);
        ebook.applyDiscount(0);

        assertEquals(9.99,ebook.getDiscountedPrice(),0.001);
    }

    @Test
    void shouldRejectNegativeRate(){
        DigitalProduct ebook = new DigitalProduct(1L,"E-book",9.99,"/download1/1",3.5);

        assertThrows(IllegalArgumentException.class,() -> ebook.applyDiscount(-0.02));
    }

    @Test
    void shouldRejectRateAboveMaxRate(){
        DigitalProduct ebook = new DigitalProduct(1L,"E-book",9.99,"/download1/1",3.5);

        assertThrows(IllegalArgumentException.class,() -> ebook.applyDiscount(0.50));
    }



}
