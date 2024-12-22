package com.game.platform.model.elements.fixed.walls;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FloorTest {
    private Floor floor;

    @BeforeEach
    public void setUp() throws IOException {
        floor = new Floor(5,5,1,1);
    }

    @Test
    public void testGetSpritePath() {
        assertEquals("src/main/resources/Sprites/Walls/floor.png", floor.getSpritePath());
    }
}
