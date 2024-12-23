package com.game.platform.model.elements.player;

import com.game.platform.model.Arena.Arena;
import com.game.platform.model.elements.CollisionBox;
import com.game.platform.model.elements.Vector;
import com.game.platform.model.elements.player.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PlayerStateTest {

    private Player player;
    private Arena arena;

    @BeforeEach
    void setUp() throws Exception {
        arena = mock(Arena.class);
        when(arena.getGravity()).thenReturn(1.0);
        when(arena.getFriction()).thenReturn(0.9);
        when(arena.isEmpty(any(CollisionBox.class))).thenReturn(false);
        player = new Player(0, 0, 50, 50, arena);
    }

    @Test
    void testGroundStateToWalkingStateTransition() {
        player.setVelocity(new Vector(1.0, 0));
        player.setState(new GroundState(player));

        PlayerState nextState = player.getNextState();
        assertTrue(nextState instanceof WalkingState);
    }

    @Test
    void testWalkingStateToRunningStateTransition() {
        player.setVelocity(new Vector(RunningState.MIN_VELOCITY, 0));
        player.setState(new WalkingState(player));

        PlayerState nextState = player.getNextState();
        assertTrue(nextState instanceof RunningState);
    }

    @Test
    void testRunningStateToGroundStateTransition() {
        player.setVelocity(new Vector(0.5, 0));
        player.setState(new RunningState(player));

        PlayerState nextState = player.getNextState();
        assertTrue(nextState instanceof GroundState);
    }

    @Test
    void testJumpingStateToFallingStateTransition() {
        player.setVelocity(new Vector(0, 1.0));
        player.setState(new JumpingState(player));

        player.updateVelocity();
        PlayerState nextState = player.getNextState();
        assertTrue(nextState instanceof FallingState);
    }

    @Test
    void testFallingStateToGroundStateTransition() {
        when(arena.isEmpty(any(CollisionBox.class))).thenReturn(false);

        player.setVelocity(new Vector(0, 1.0));
        player.setState(new FallingState(player));

        PlayerState nextState = player.getNextState();
        assertTrue(nextState instanceof GroundState);
    }

}
