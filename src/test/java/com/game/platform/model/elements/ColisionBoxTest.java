package com.game.platform.model.elements;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ColisionBoxTest {

    @Test
    void testSetPosition() {
        CollisionBox box = new CollisionBox(new Position(0, 0), 10, 10);
        Position newPosition = new Position(5, 15);
        box.setPosition(newPosition);
        assertEquals(newPosition, box.getPosition());
    }

    @Test
    void testGetPosition() {
        Position position = new Position(5, 10);
        CollisionBox box = new CollisionBox(position, 10, 10);
        assertEquals(position, box.getPosition());
    }

    @Test
    void testGetWidth() {
        CollisionBox box = new CollisionBox(new Position(0, 0), 20, 10);
        assertEquals(20, box.getWidth());
    }

    @Test
    void testGetHeight() {
        CollisionBox box = new CollisionBox(new Position(0, 0), 10, 25);
        assertEquals(25, box.getHeight());
    }

    @Test
    void testCollidesWith() {
        CollisionBox box1 = new CollisionBox(new Position(0, 0), 10, 10);
        CollisionBox box2 = new CollisionBox(new Position(5, 5), 10, 10);
        CollisionBox box3 = new CollisionBox(new Position(20, 20), 5, 5);

        assertTrue(box1.collidesWith(box2));
        assertFalse(box1.collidesWith(box3));
    }
}
