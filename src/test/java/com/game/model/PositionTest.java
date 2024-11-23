package com.game.model;

import com.game.platform.model.elements.Position;
import net.jqwik.api.ForAll;
import net.jqwik.api.Property;

import static org.junit.jupiter.api.Assertions.*;

class PositionTest {

    @Property
    void goLeft(@ForAll int x, @ForAll int y) {
        Position position = new Position(x, y);
        Position leftPosition = position.goLeft();

        assertEquals(x - 1, leftPosition.getX());
        assertEquals(y, leftPosition.getY());
    }

    @Property
    void goRight(@ForAll int x, @ForAll int y) {
        Position position = new Position(x, y);
        Position rightPosition = position.goRight();

        assertEquals(x + 1, rightPosition.getX());
        assertEquals(y, rightPosition.getY());
    }

    @Property
    void goUp(@ForAll int x, @ForAll int y) {
        Position position = new Position(x, y);
        Position upPosition = position.goUp();

        assertEquals(x, upPosition.getX());
        assertEquals(y - 1, upPosition.getY());
    }

    @Property
    void goDown(@ForAll int x, @ForAll int y) {
        Position position = new Position(x, y);
        Position downPosition = position.goDown();

        assertEquals(x, downPosition.getX());
        assertEquals(y + 1, downPosition.getY());
    }
}