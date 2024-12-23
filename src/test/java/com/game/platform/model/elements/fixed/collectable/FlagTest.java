package com.game.platform.model.elements.fixed.collectable;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

public class FlagTest {
    private Flag flag;

    @BeforeEach
    public void setUp() throws IOException {
        flag = new Flag(5, 5, 2, 2);
    }

    @Test
    public void testGetSpritePath() {
        assertEquals("src/main/resources/Sprites/Flag/Flag.png", flag.getSpritePath());
    }
}