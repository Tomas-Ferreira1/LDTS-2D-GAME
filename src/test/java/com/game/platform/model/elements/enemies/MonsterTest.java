package com.game.platform.model.elements.enemies;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MonsterTest {
    private Monster monster;

    @BeforeEach
    public void setUp() throws IOException {
        monster = new Monster(5, 5, 6, 4);
    }

    @Test
    public void testGetSpritePath() {
        assertEquals("src/main/resources/Sprites/Enemies/monsterLeft.png", monster.getSpritePath());
    }

    @Test
    public void testGetSpritePathWhenRight() {
        monster.setSideMovementRight();
        assertEquals("src/main/resources/Sprites/Enemies/monsterRight.png", monster.getSpritePath());
    }

    @Test
    public void testInitialSideMovement() {
        assertEquals("left", monster.getSideMovement());
    }

    @Test
    public void testSetSideMovementLeft() {
        monster.setSideMovementLeft();
        assertEquals("left", monster.getSideMovement());
    }

    @Test
    public void testSetSideMovementRight() {
        monster.setSideMovementRight();
        assertEquals("right", monster.getSideMovement());
    }

    @Test
    public void testChangeSideMovement() {
        monster.changeSideMovement();
        assertEquals("right", monster.getSideMovement());
        monster.changeSideMovement();
        assertEquals("left", monster.getSideMovement());
    }
}
