package com.game.platform.states;

import com.game.platform.controller.Controller;
import com.game.platform.controller.game.ArenaController;
import com.game.platform.model.Arena.Arena;
import com.game.platform.states.GameState;
import com.game.platform.view.View;
import com.game.platform.view.game.GameView;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GameStateTest {

    private Arena mockArena;
    private GameState gameState;

    @BeforeEach
    void setUp() throws IOException {
        mockArena = mock(Arena.class);
        gameState = new GameState(mockArena);
    }

    @Test
    void testGetView() {
        View<Arena> view = gameState.getView();
        assertNotNull(view);
        assertTrue(view instanceof GameView);
        assertEquals(mockArena, view.getModel());
    }

    @Test
    void testGetController() {
        Controller<Arena> controller = gameState.getController();
        assertNotNull(controller);
        assertTrue(controller instanceof ArenaController);
        assertEquals(mockArena, controller.getModel());
    }

    @Test
    void testGetModel() {
        assertEquals(mockArena, gameState.getModel());
    }
}