package com.game.platform.controller.menu;

import com.game.platform.Application;
import com.game.platform.GUI.GUI;
import com.game.platform.model.Menu.Menu;
import com.game.platform.states.GameState;
import com.game.platform.states.HelpState;
import com.game.platform.model.Menu.HelpMenu;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.mockito.Mockito.*;

class MenuControllerTest {
    private Menu menu;
    private MenuController controller;
    private Application application;

    @BeforeEach
    void setUp() {
        menu = mock(Menu.class);
        application = mock(Application.class);
        controller = new MenuController(menu);
    }

    @Test
    void testStepUpAction() throws IOException {
        controller.step(application, GUI.Action.UP, 0);
        verify(menu, times(1)).previousEntry();
    }

    @Test
    void testStepDownAction() throws IOException {
        controller.step(application, GUI.Action.DOWN, 0);
        verify(menu, times(1)).nextEntry();
    }

    @Test
    void testStepSelectExit() throws IOException {
        when(menu.isSelectedExit()).thenReturn(true);
        controller.step(application, GUI.Action.SELECT, 0);
        verify(application, times(1)).setState(null);
    }

    @Test
    void testStepSelectHelp() throws IOException {
        when(menu.isSelectedHelp()).thenReturn(true);
        controller.step(application, GUI.Action.SELECT, 0);
        verify(application, times(1)).setState(any(HelpState.class));
    }

    @Test
    void testStepSelectStart() throws IOException {
        when(menu.isSelectedStart()).thenReturn(true);
        controller.step(application, GUI.Action.SELECT, 0);
        verify(application, times(1)).setState(any(GameState.class));
    }
}
