package com.game.platform.controller.menu;

import com.game.platform.Application;
import com.game.platform.GUI.GUI;
import com.game.platform.model.Menu.DeadMenu;
import com.game.platform.states.DeadState;
import com.game.platform.states.GameState;
import com.game.platform.states.MenuState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.mockito.Mockito.*;

public class DeadControllerTest {
    private DeadMenu deadMenu;
    private DeadController controller;
    private Application application;

    @BeforeEach
    void setUp() {
        deadMenu = mock(DeadMenu.class);
        application = mock(Application.class);
        controller = new DeadController(deadMenu);
    }

    @Test
    void testStepUpAction() throws IOException {
        controller.step(application, GUI.Action.UP, 0);
        verify(deadMenu, times(1)).previousEntry();
    }

    @Test
    void testStepDownAction() throws IOException {
        controller.step(application, GUI.Action.DOWN, 0);
        verify(deadMenu, times(1)).nextEntry();
    }

    @Test
    void testStepSelectStart() throws IOException {
        when(deadMenu.isSelectedStart()).thenReturn(true);
        controller.step(application, GUI.Action.SELECT, 0);
        verify(application, times(1)).setState(any(GameState.class));
    }

    @Test
    void testStepSelectExit() throws IOException {
        when(deadMenu.isSelectedExit()).thenReturn(true);
        controller.step(application, GUI.Action.SELECT, 0);
        verify(application, times(1)).setState(null);
    }
}
