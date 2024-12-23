package com.game.platform.model.elements.enemies.fixed;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
public class ReverseTrapTest {
    private ReverseTrap reverseTrap;

    @BeforeEach
    public void setUp() throws IOException {
        reverseTrap = new ReverseTrap(5, 5, 6, 4);
    }

    @Test
    public void testGetSpritePath() {
        assertEquals("src/main/resources/Sprites/Walls/trap2.png", reverseTrap.getSpritePath());
    }
}