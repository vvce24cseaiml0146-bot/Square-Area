
package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AppTest {

    @Test
    public void testAreaOfSquare() {
        assertEquals(25, App.calculateArea(5));
    }

    @Test
    public void testAreaOfSmallSquare() {
        assertEquals(16, App.calculateArea(4));
    }

    @Test
    public void testAreaOfLargeSquare() {
        assertEquals(100, App.calculateArea(10));
    }

    @Test
    public void testAreaOfZeroSide() {
        assertEquals(0, App.calculateArea(0));
    }

    @Test
    public void testNegativeSide() {
        assertThrows(
            IllegalArgumentException.class,
            () -> App.calculateArea(-5)
        );
    }
}
