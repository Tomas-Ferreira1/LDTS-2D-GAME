package com.game.platform.controller.game;

import com.game.platform.Application;
import com.game.platform.GUI.GUI;
import com.game.platform.model.Arena.Arena;
import com.game.platform.model.elements.CollisionBox;
import com.game.platform.model.elements.Position;
import com.game.platform.model.elements.Vector;
import com.game.platform.model.elements.fixed.background.Portal;
import com.game.platform.model.elements.player.Player;
import com.game.platform.model.elements.player.PlayerState;
import com.game.platform.model.elements.player.GroundState;
import com.game.platform.model.elements.player.JumpingState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.io.IOException;
import java.util.Collections;

import static org.mockito.Mockito.*;

class PlayerControllerTest {

    private PlayerController playerController;

    @Mock
    private Arena mockArena;

    @Mock
    private Player mockPlayer;

    @Mock
    private PlayerState mockState;

    @Mock
    private Application mockApplication;

    @Mock
    private Portal mockPortal;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        when(mockArena.getPlayer()).thenReturn(mockPlayer);
        when(mockPlayer.getCollisionBox()).thenReturn(new CollisionBox(new Position(5, 5), 2, 2));

        playerController = new PlayerController(mockArena);
    }

    @Test
    void testPlayerMovesRight() throws IOException {
        Vector rightVelocity = new Vector(5, 0);
        when(mockPlayer.moveRight()).thenReturn(rightVelocity);

        playerController.step(mockApplication, GUI.Action.RIGHT, 1000);

        verify(mockPlayer).setVelocity(rightVelocity);
        verify(mockPlayer).putFacingRight(true);
    }

    @Test
    void testPlayerJumps() throws IOException {
        Vector jumpVelocity = new Vector(0, -10);
        when(mockPlayer.jump()).thenReturn(jumpVelocity);

        playerController.step(mockApplication, GUI.Action.UP, 1000);

        verify(mockPlayer).setVelocity(jumpVelocity);
    }

    @Test
    void testPlayerEntersPortal() throws IOException {
        CollisionBox portalBox = new CollisionBox(new Position(5, 5), 2, 2);
        when(mockPortal.getCollisionBox()).thenReturn(portalBox);
        when(mockArena.getPortals()).thenReturn(Collections.singletonList(mockPortal));

        playerController.step(mockApplication, GUI.Action.PASS, 1000);

        verify(mockApplication).increaseMap();
    }

    @Test
    void testPlayerDoesNotEnterPortal() throws IOException {
        CollisionBox portalBox = new CollisionBox(new Position(10, 10), 2, 2); // Fora do alcance do jogador
        when(mockPortal.getCollisionBox()).thenReturn(portalBox);
        when(mockArena.getPortals()).thenReturn(Collections.singletonList(mockPortal));

        playerController.step(mockApplication, GUI.Action.PASS, 1000);

        verify(mockApplication, never()).increaseMap();
    }

    @Test
    void testPlayerStateUpdatesToGroundState() throws IOException {
        when(mockPlayer.getNextState()).thenReturn(null);

        playerController.step(mockApplication, GUI.Action.NONE, 1000);

        verify(mockPlayer).setState(any(GroundState.class));
    }

    @Test
    void testPlayerStateTransitionsToNext() throws IOException {
        PlayerState nextState = new JumpingState(mockPlayer);
        when(mockPlayer.getNextState()).thenReturn(nextState);

        playerController.step(mockApplication, GUI.Action.NONE, 1000);

        verify(mockPlayer).setState(nextState);
    }

    @Test
    void testPlayerIdleUpdatesVelocity() throws IOException {
        Vector updatedVelocity = new Vector(0, 0);
        when(mockPlayer.updateVelocity()).thenReturn(updatedVelocity);

        playerController.step(mockApplication, GUI.Action.NONE, 1000);

        verify(mockPlayer).setVelocity(updatedVelocity);
    }

    @Test
    void testPlayerUpdatesPosition() throws IOException {
        Position updatedPosition = new Position(15, 15);
        when(mockPlayer.updatePosition()).thenReturn(updatedPosition);

        playerController.step(mockApplication, GUI.Action.NONE, 1000);

        verify(mockPlayer).setPosition(updatedPosition);
    }
}
