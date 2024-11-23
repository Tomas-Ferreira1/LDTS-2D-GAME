package com.game.model;

import com.game.platform.model.elements.CollisionBox;
import com.game.platform.model.elements.Position;
import net.jqwik.api.ForAll;
import net.jqwik.api.Property;

import static org.junit.jupiter.api.Assertions.*;

public class ColisionBoxTests {

    @Property
    void testSetPosition(@ForAll int x, @ForAll int y) {
        CollisionBox box = new CollisionBox(new Position(0, 0), 10, 10);
        Position newPosition = new Position(x, y);

        box.setPosition(newPosition);
        assertEquals(newPosition, box.getPosition());
    }

    @Property
    void testGetPosition(@ForAll int x, @ForAll int y) {
        Position position = new Position(x, y);
        CollisionBox box = new CollisionBox(position, 10, 10);

        assertEquals(position, box.getPosition());
    }

    @Property
    void testGetWidth(@ForAll int width) {
        int validWidth = Math.abs(width) + 1; // Garantir largura positiva
        CollisionBox box = new CollisionBox(new Position(0, 0), validWidth, 10);

        assertEquals(validWidth, box.getWidth());
    }

    @Property
    void testGetHeight(@ForAll int height) {
        int validHeight = Math.abs(height) + 1; // Garantir altura positiva
        CollisionBox box = new CollisionBox(new Position(0, 0), 10, validHeight);

        assertEquals(validHeight, box.getHeight());
    }
}
