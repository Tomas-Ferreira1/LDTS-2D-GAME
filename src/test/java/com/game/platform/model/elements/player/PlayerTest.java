package com.game.platform.model.elements.player;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PlayerTest {
    private Player player;

    @BeforeEach
    public void setUp() throws IOException {
        player = new Player(5, 5, 7, 8);
    }

    @Test
    public void testInitialLives() {
        assertEquals(3, player.getLives());
    }

    @Test
    public void testDecreaseLives() {
        player.decreaseLives();
        assertEquals(2, player.getLives());
    }

    @Test
    public void testIncreaseLives() {
        player.increaseLives();
        assertEquals(4, player.getLives());
    }

}
