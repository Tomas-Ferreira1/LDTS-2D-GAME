package com.game.model;

import com.game.platform.model.elements.CollisionBox;
import com.game.platform.model.elements.Element;
import com.game.platform.model.elements.Position;
import net.jqwik.api.ForAll;
import net.jqwik.api.Property;

import static org.junit.jupiter.api.Assertions.*;

public class ElementTest {

    @Property
    void testGetPosition(@ForAll int x, @ForAll int y) {

        Element element = new Element(x, y);

        assertEquals(x, element.getPosition().getX());
        assertEquals(y, element.getPosition().getY());
    }

    @Property
    void testSetPosition(@ForAll int x, @ForAll int y) {

        Element element = new Element(0, 0);
        Position newPosition = new Position(x, y);

        element.setPosition(newPosition);

        assertEquals(newPosition, element.getPosition());
        assertEquals(newPosition, element.getCollisionBox().getPosition());
    }
}


