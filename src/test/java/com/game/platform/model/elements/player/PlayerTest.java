package com.game.platform.model.elements.player;

import com.game.platform.model.Arena.Arena;
import com.game.platform.model.elements.CollisionBox;
import com.game.platform.model.elements.Position;
import com.game.platform.model.elements.Vector;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;

import java.io.IOException;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class PlayerTest {
    private Player player;
    private Arena mockArena;

    @BeforeEach
    public void setUp() throws IOException {
        mockArena = mock(Arena.class);
        player = new Player(5, 5,7,7, mockArena);
    }

    @Test
    public void testInitialLives() {
        assertEquals(1, player.getLives());
    }

    @Test
    public void testDecreaseLives() {
        player.decreaseLives();
        assertEquals(0, player.getLives());
    }

    @Test
    public void testIncreaseLives() {
        player.increaseLives();
        assertEquals(2, player.getLives());
    }

    @Test
    public void testDecreaseLivesWithCooldown() throws InterruptedException {
        player.decreaseLives();
        assertEquals(0, player.getLives());
        player.decreaseLives();
        assertEquals(0, player.getLives());

        Thread.sleep(1100);
        player.decreaseLives();
        assertEquals(-1, player.getLives());
    }

    @Test
    public void testStateTransition() {
        assertFalse(player.isJumping());
        player.setState(new JumpingState(player));
        assertTrue(player.isJumping());
    }

    @Test
    public void testUpdatePosition() {
        player.setVelocity(new Vector(2, 3));
        Position updatedPosition = player.updatePosition();

        assertEquals(7, updatedPosition.getX());
        assertEquals(8, updatedPosition.getY());
    }

    @Test
    public void testGetAnimation() {
        assertEquals("idle", player.getAnimation());

        player.setState(new JumpingState(player));
        assertEquals("jumping", player.getAnimation());

        player.setState(new FallingState(player));
        assertEquals("falling", player.getAnimation());

        player.setState(new RunningState(player));
        assertEquals("running", player.getAnimation());
    }

    @Test
    public void testIsOnGround() {
        when(mockArena.isEmpty(ArgumentMatchers.any(CollisionBox.class))).thenReturn(false);
        assertTrue(player.isOnGround());

        when(mockArena.isEmpty(ArgumentMatchers.any(CollisionBox.class))).thenReturn(true);
        assertFalse(player.isOnGround());
    }

    @Test
    public void testCooldownActive() throws InterruptedException {
        assertFalse(player.isCooldownActive());
        player.decreaseLives();
        assertTrue(player.isCooldownActive());
        Thread.sleep(1100);
        assertFalse(player.isCooldownActive());
    }

    @Test
    public void testPutIsFinal() {
        assertFalse(player.isFinal());
        player.putIsFinal();
        assertTrue(player.isFinal());
    }

    @Test
    public void testFacingDirection() {
        assertTrue(player.isFacingRight());
        player.putFacingRight(false);
        assertFalse(player.isFacingRight());
    }

    @Test
    public void testVelocitySettersAndGetters() {
        Vector newVelocity = new Vector(1.5, -2.0);
        player.setVelocity(newVelocity);
        assertEquals(1.5, player.getVelocity().x());
        assertEquals(-2.0, player.getVelocity().y());
    }

    @Test
    public void testAccelaration() {
        assertEquals(0.8, player.getAccelarationX());
        assertEquals(3.0, player.getAccelarationY());
    }

    @Test
    public void testMaxVelocity() {
        assertEquals(3.0, player.getMaxVelocityX());
        assertEquals(3.0, player.getMaxVelocityY());
    }
}
