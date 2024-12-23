package com.game.platform.model.elements;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class VectorTest {

    @Test
    void testConstructorAndGetters() {
        Vector vector = new Vector(5.0, -3.0);
        assertEquals(5.0, vector.x());
        assertEquals(-3.0, vector.y());
    }

    @Test
    void testZeroVector() {
        Vector vector = new Vector(0.0, 0.0);
        assertEquals(0.0, vector.x());
        assertEquals(0.0, vector.y());
    }

    @Test
    void testPositiveCoordinates() {
        Vector vector = new Vector(10.5, 20.8);
        assertEquals(10.5, vector.x());
        assertEquals(20.8, vector.y());
    }

    @Test
    void testNegativeCoordinates() {
        Vector vector = new Vector(-15.2, -9.3);
        assertEquals(-15.2, vector.x());
        assertEquals(-9.3, vector.y());
    }
}
