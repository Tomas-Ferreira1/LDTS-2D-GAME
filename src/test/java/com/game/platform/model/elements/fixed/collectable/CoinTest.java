package com.game.platform.model.elements.fixed.collectable;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

public class CoinTest {
    private Coin coin;

    @BeforeEach
    public void setUp() throws IOException {
        coin = new Coin(5,5,2,2);
    }

    @Test
    public void testGetSpritePath() {
        assertEquals("src/main/resources/Sprites/Coin/coin.png", coin.getSpritePath());
    }

    @Test
    public void testInitialCollectedState() {
        assertFalse(coin.isCollected());
    }

    @Test
    public void testCollect() {
        coin.collect();
        assertTrue(coin.isCollected());
    }
}
