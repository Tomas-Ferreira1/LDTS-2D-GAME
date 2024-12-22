package com.game.platform.model.elements.fixed.background;

import com.game.platform.model.elements.fixed.background.Cloud;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

public class CloudTest {
    private Cloud cloud;

    @BeforeEach
    public void setUp() throws IOException {
        cloud = new Cloud(5, 5, 2, 2);
    }

    @Test
    public void testGetSpritePath() {
        assertEquals("src/main/resources/Sprites/Background/cloud.png", cloud.getSpritePath());
    }
}

