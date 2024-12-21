package com.game.platform.controller.game;

import com.game.platform.Application;
import com.game.platform.GUI.GUI;
import com.game.platform.model.Arena.Arena;
import com.game.platform.model.elements.player.Player;
import com.game.platform.states.DeadState;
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
}
