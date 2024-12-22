package com.game.platform.model.elements.enemies;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FlyMonsterTest {
    private FlyMonster flyMonster;

    @BeforeEach
    public void setUp() throws IOException {
        flyMonster = new FlyMonster(5, 5, 6, 4);
    }

    @Test
    public void testGetSpritePathWhenLeft() {
        assertEquals("src/main/resources/Sprites/Enemies/FlyMonsterLeft.png", flyMonster.getSpritePath());
    }

    @Test
    public void testGetSpritePathWhenRight() {
        flyMonster.setSideMovementRight();
        assertEquals("src/main/resources/Sprites/Enemies/FlyMonsterRight.png", flyMonster.getSpritePath());
    }

    @Test
    public void testInitialSideMovement() {
        assertEquals("left", flyMonster.getSideMovement());
    }

    @Test
    public void testSetSideMovementLeft() {
        flyMonster.setSideMovementLeft();
        assertEquals("left", flyMonster.getSideMovement());
    }

    @Test
    public void testSetSideMovementRight() {
        flyMonster.setSideMovementRight();
        assertEquals("right", flyMonster.getSideMovement());
    }

    @Test
    public void testChangeSideMovement() {
        flyMonster.changeSideMovement();
        assertEquals("right", flyMonster.getSideMovement());
        flyMonster.changeSideMovement();
        assertEquals("left", flyMonster.getSideMovement());
    }
}
