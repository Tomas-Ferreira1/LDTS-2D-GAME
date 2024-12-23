package com.game.platform.states;

import com.game.platform.controller.Controller;
import com.game.platform.controller.menu.WinController;
import com.game.platform.model.Menu.WinMenu;
import com.game.platform.states.WinState;
import com.game.platform.view.Menu.WinMenuVIew;
import com.game.platform.view.View;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class WinStateTest {

    private WinMenu mockWinMenu;
    private WinState winState;

    @BeforeEach
    void setUp() throws IOException {
        mockWinMenu = mock(WinMenu.class);

        winState = new WinState(mockWinMenu);
    }

    @Test
    void testConstructor() throws IOException {
        assertNotNull(winState.getModel());
        assertEquals(mockWinMenu, winState.getModel());
    }

    @Test
    void testGetView() throws IOException {
        View<WinMenu> view = winState.getView();
        assertNotNull(view);
        assertTrue(view instanceof WinMenuVIew);
    }

    @Test
    void testGetController() {
        Controller<WinMenu> controller = winState.getController();
        assertNotNull(controller);
        assertTrue(controller instanceof WinController);
    }
}