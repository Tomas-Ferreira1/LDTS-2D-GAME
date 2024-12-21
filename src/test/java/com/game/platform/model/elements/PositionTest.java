package com.game.platform.model.elements;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PositionTest {

    @Test
    void goLeft() {
        Position position = new Position(5, 10);
        Position leftPosition = position.goLeft();

        assertEquals(4, leftPosition.getX());
        assertEquals(10, leftPosition.getY());
    }

    @Test
    void goRight() {
        Position position = new Position(5, 10);
        Position rightPosition = position.goRight(2);

        assertEquals(7, rightPosition.getX());
        assertEquals(10, rightPosition.getY());
    }

    @Test
    void goUp() {
        Position position = new Position(5, 10);
        Position upPosition = position.goUp();

        assertEquals(5, upPosition.getX());
        assertEquals(9, upPosition.getY());
    }

    @Test
    void goDown() {
        Position position = new Position(5, 10);
        Position downPosition = position.goDown();

        assertEquals(5, downPosition.getX());
        assertEquals(11, downPosition.getY());
    }
}
