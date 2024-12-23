package com.game.platform.model.elements.fixed.collectable;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

public class ShieldTest {
    private Shield shield;

    @BeforeEach
    public void setUp() throws IOException {
        shield = new Shield(5, 5, 2, 2);
    }

    @Test
    public void testGetSpritePath() {
        assertEquals("src/main/resources/Sprites/Shield/Shield.png", shield.getSpritePath());
    }
}
