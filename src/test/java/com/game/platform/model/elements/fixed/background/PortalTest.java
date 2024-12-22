package com.game.platform.model.elements.fixed.background;

import com.game.platform.model.elements.fixed.background.Portal;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;


public class PortalTest {
    private Portal portal;

    @BeforeEach
    public void setUp() throws IOException {
        portal = new Portal(5, 5, 2, 2);
    }

    @Test
    public void testGetSpritePath() {
        assertEquals("src/main/resources/Sprites/Walls/portal.png", portal.getSpritePath());
    }
}

