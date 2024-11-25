package com.game.platform.model.elements;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ElementTest {

    @Test
    void testGetPosition() {
        Element element = new Element(5, 10);
        assertEquals(5, element.getPosition().getX());
        assertEquals(10, element.getPosition().getY());
    }

    @Test
    void testSetPosition() {
        Element element = new Element(0, 0);
        Position newPosition = new Position(7, 14);
        element.setPosition(newPosition);
        assertEquals(newPosition, element.getPosition());
        assertEquals(newPosition, element.getCollisionBox().getPosition());
    }
}
