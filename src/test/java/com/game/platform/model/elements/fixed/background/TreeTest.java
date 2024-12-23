package com.game.platform.model.elements.fixed.background;

import com.game.platform.model.elements.fixed.background.Tree;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

public class TreeTest {
    private Tree tree;

    @BeforeEach
    public void setUp() throws IOException {
        tree = new Tree(5, 5, 2, 2);
    }

    @Test
    public void testGetSpritePath() {
        assertEquals("src/main/resources/Sprites/Background/tree.png", tree.getSpritePath());
    }
}
