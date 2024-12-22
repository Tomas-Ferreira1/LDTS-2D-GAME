package com.game.platform.controller.game;

import com.game.platform.Application;
import com.game.platform.GUI.GUI;
import com.game.platform.model.Arena.Arena;
import com.game.platform.model.elements.player.Player;
import com.game.platform.states.DeadState;
import com.game.platform.states.MenuState;
import com.game.platform.states.WinState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.io.IOException;

import static org.mockito.Mockito.*;

class ArenaControllerTest {

    private ArenaController arenaController;

    @Mock
    private Arena mockArena;

    @Mock
    private Player mockPlayer;

    @Mock
    private Application mockApplication;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        when(mockArena.getPlayer()).thenReturn(mockPlayer);

        arenaController = new ArenaController(mockArena);
    }

    @Test
    void testPlayerDies() throws IOException {
        when(mockPlayer.getLives()).thenReturn(0);

        arenaController.step(mockApplication, GUI.Action.NONE, 0);

        verify(mockApplication).resetMap();
        verify(mockApplication).setState(any(DeadState.class));
    }

    @Test
    void testStepActionQuit() throws IOException {
        arenaController.step(mockApplication, GUI.Action.QUIT, 0);

        verify(mockApplication).setState(any(MenuState.class));
    }

    @Test
    void testPlayerWins() throws IOException {
        when(mockPlayer.isFinal()).thenReturn(true);

        arenaController.step(mockApplication, GUI.Action.NONE, 0);

        verify(mockApplication).setState(any(WinState.class));
    }

    @Test
    void testStepNormalAction() throws IOException {
        when(mockPlayer.getLives()).thenReturn(3);
        when(mockPlayer.isFinal()).thenReturn(false);

        arenaController.step(mockApplication, GUI.Action.LEFT, 0);

        verify(mockApplication, never()).resetMap();
        verify(mockApplication, never()).setState(any());
    }
}
