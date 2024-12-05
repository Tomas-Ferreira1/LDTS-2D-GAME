package com.game.platform.model.Arena;

import com.game.platform.model.elements.CollisionBox;
import com.game.platform.model.elements.enemies.Enemy;
import com.game.platform.model.elements.fixed.collectable.Coin;
import com.game.platform.model.elements.fixed.collectable.Collectable;
import com.game.platform.model.elements.fixed.walls.Walls;
import com.game.platform.model.elements.player.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class ArenaTest {
    private Arena arena;
    private Player player;
    private Collectable collectable;
    private Enemy enemy;
    private Walls wall;

    @BeforeEach
    public void setUp() {
        arena = new Arena(10, 10);
        player = mock(Player.class);
        enemy = mock(Enemy.class);
        collectable = mock(Collectable.class);
        wall = mock(Walls.class);

        arena.setPlayer(player);
        arena.setCollectables(Arrays.asList(collectable));
        arena.setEnemies(Arrays.asList(enemy));
        arena.setWalls(Arrays.asList(wall));
    }
    @Test
    public void testGetWidth() {
        assertEquals(10, arena.getWidth());
    }

    @Test
    public void testGetHeight() {
        assertEquals(10, arena.getHeight());
    }

    @Test
    public void testIsEmpty() {
        CollisionBox playerBox = mock(CollisionBox.class);
        when(wall.getCollisionBox()).thenReturn(playerBox);
        when(playerBox.collidesWith(any(CollisionBox.class))).thenReturn(false);
        assertTrue(arena.isEmpty(playerBox));
    }

    @Test
    public void testIsEmptyFalse() {
        CollisionBox playerBox = mock(CollisionBox.class);
        when(wall.getCollisionBox()).thenReturn(playerBox);
        when(playerBox.collidesWith(any(CollisionBox.class))).thenReturn(true);
        assertFalse(arena.isEmpty(playerBox));
    }

    @Test
    public void testIsEnemy() {
        CollisionBox enemyBox = mock(CollisionBox.class);
        when(enemy.getCollisionBox()).thenReturn(enemyBox);
        when(enemyBox.collidesWith(any(CollisionBox.class))).thenReturn(true);
        assertTrue(arena.isEnemy(enemyBox));
    }

    @Test
    public void testIsEnemyFalse() {
        CollisionBox enemyBox = mock(CollisionBox.class);
        when(enemy.getCollisionBox()).thenReturn(enemyBox);
        when(enemyBox.collidesWith(any(CollisionBox.class))).thenReturn(false);
        assertFalse(arena.isEnemy(enemyBox));
    }

    @Test
    public void testIsCollectable() {
        CollisionBox collectableBox = mock(CollisionBox.class);
        when(collectable.getCollisionBox()).thenReturn(collectableBox);
        when(collectableBox.collidesWith(any(CollisionBox.class))).thenReturn(true);
        assertTrue(arena.isCollectable(collectableBox));
    }

    @Test
    public void testIsCollectableFalse() {
        CollisionBox collectableBox = mock(CollisionBox.class);
        when(collectable.getCollisionBox()).thenReturn(collectableBox);
        when(collectableBox.collidesWith(any(CollisionBox.class))).thenReturn(false);
        assertFalse(arena.isCollectable(collectableBox));
    }

    @Test
    public void testPlusNumberCollected() {
        int initialCollected = arena.getNumber_collected();
        arena.plus_number_collected();
        assertEquals(initialCollected + 1, arena.getNumber_collected());
    }

    @Test
    public void testSetPlayer() {
        arena.setPlayer(player);
        assertEquals(player, arena.getPlayer());
    }

    @Test
    public void testGetWalls() {
        assertEquals(1, arena.getWalls().size());
        assertEquals(wall, arena.getWalls().getFirst());
    }

    @Test
    public void testGetEnemies() {
        assertEquals(1, arena.getEnemies().size());
        assertEquals(enemy, arena.getEnemies().getFirst());
    }

    @Test
    public void testGetCollectables() {
        assertEquals(1, arena.getCollectables().size());
        assertEquals(collectable, arena.getCollectables().getFirst());
    }
}
