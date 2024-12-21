package com.game.platform.model.Arena;

import com.game.platform.model.elements.enemies.Enemy;
import com.game.platform.model.elements.fixed.collectable.Collectable;
import com.game.platform.model.elements.fixed.walls.Walls;
import com.game.platform.model.elements.player.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class LoadMapArenaTest {
    private LoadMapArena loadMapArena;

    @BeforeEach
    public void setUp() throws IOException {
        loadMapArena = new LoadMapArena(1);
    }

    @Test
    public void testGetWidth() {
        assertEquals(187, loadMapArena.getWidth());
    }

    @Test
    public void testGetHeight() {
        assertEquals(50, loadMapArena.getHeight());
    }

    @Test
    public void testCreateWalls() throws IOException {
        List<Walls> walls = loadMapArena.createWalls();
        assertFalse(walls.isEmpty());
    }

    @Test
    public void testCreateCollectables() throws IOException {
        List<Collectable> collectables = loadMapArena.createCollectables();
        assertFalse(collectables.isEmpty());
    }

    @Test
    public void testCreateEnemies() throws IOException {
        List<Enemy> enemies = loadMapArena.createEnemies();
        assertFalse(enemies.isEmpty());
    }

    /*@Test
    public void testCreatePlayer() throws IOException {
        Player player = loadMapArena.createPlayer();
        assertNotNull(player);
    }*/
}
