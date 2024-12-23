package com.game.platform.controller.menu;

import com.game.platform.Application;
import com.game.platform.GUI.GUI;
import com.game.platform.model.Menu.WinMenu;
import com.game.platform.states.GameState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.mockito.Mockito.*;

public class WinControllerTest {
    private WinMenu winMenu;
    private WinController controller;
    private Application application;

    @BeforeEach
    void setUp() {
        winMenu = mock(WinMenu.class);
        application = mock(Application.class);
        controller = new WinController(winMenu);
    }

    @Test
    void testStepUpAction() throws IOException {
        controller.step(application, GUI.Action.UP, 0);
        verify(winMenu, times(1)).previousEntry();
    }

    @Test
    void testStepDownAction() throws IOException {
        controller.step(application, GUI.Action.DOWN, 0);
        verify(winMenu, times(1)).nextEntry();
    }

    @Test
    void testStepSelectExit() throws IOException {
        when(winMenu.isSelectedExit()).thenReturn(true);
        controller.step(application, GUI.Action.SELECT, 0);
        verify(application, times(1)).setState(null);
    }

    @Test
    void testStepSelectStart() throws IOException {
        when(winMenu.isSelectedStart()).thenReturn(true);
        controller.step(application, GUI.Action.SELECT, 0);
        verify(application, times(1)).setState(any(GameState.class));
    }
}
