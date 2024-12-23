package com.game.platform.controller.menu;

import com.game.platform.Application;
import com.game.platform.GUI.GUI;
import com.game.platform.model.Menu.HelpMenu;
import com.game.platform.states.MenuState;
import com.game.platform.model.Menu.Menu;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.mockito.Mockito.*;

public class HelpControllerTest {
    private HelpMenu helpMenu;
    private HelpController controller;
    private Application application;

    @BeforeEach
    void setUp() {
        helpMenu = mock(HelpMenu.class);
        application = mock(Application.class);
        controller = new HelpController(helpMenu);
    }

    @Test
    void testStepUpAction() throws IOException {
        controller.step(application, GUI.Action.UP, 0);
        verify(helpMenu, times(1)).previousEntry();
    }

    @Test
    void testStepDownAction() throws IOException {
        controller.step(application, GUI.Action.DOWN, 0);
        verify(helpMenu, times(1)).nextEntry();
    }

    @Test
    void testStepSelectExit() throws IOException {
        when(helpMenu.isSelectedExit()).thenReturn(true);
        controller.step(application, GUI.Action.SELECT, 0);
        verify(application, times(1)).setState(any(MenuState.class));
    }
}
