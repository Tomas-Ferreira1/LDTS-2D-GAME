package com.game.platform.states;

import com.game.platform.controller.Controller;
import com.game.platform.controller.menu.MenuController;
import com.game.platform.model.Menu.Menu;
import com.game.platform.states.MenuState;
import com.game.platform.view.Menu.MenuView;
import com.game.platform.view.View;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class MenuStateTest {

    private Menu mockMenu;
    private MenuState menuState;

    @BeforeEach
    void setUp() throws IOException {
        mockMenu = mock(Menu.class);
        menuState = new MenuState(mockMenu);
    }

    @Test
    void testGetView() throws IOException {
        View<Menu> view = menuState.getView();
        assertNotNull(view);
        assertTrue(view instanceof MenuView);
        assertEquals(mockMenu, view.getModel());
    }

    @Test
    void testGetController() {
        Controller<Menu> controller = menuState.getController();

        assertNotNull(controller);
        assertTrue(controller instanceof MenuController);
        assertEquals(mockMenu, controller.getModel());
    }

    @Test
    void testGetModel() {
        assertEquals(mockMenu, menuState.getModel());
    }
}