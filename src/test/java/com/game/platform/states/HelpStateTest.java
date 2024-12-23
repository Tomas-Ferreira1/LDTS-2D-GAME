package com.game.platform.states;

import com.game.platform.controller.Controller;
import com.game.platform.controller.menu.HelpController;
import com.game.platform.model.Menu.HelpMenu;
import com.game.platform.states.HelpState;
import com.game.platform.view.Menu.HelpMenuView;
import com.game.platform.view.View;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class HelpStateTest {

    private HelpMenu mockHelpMenu;
    private HelpState helpState;

    @BeforeEach
    void setUp() throws IOException {
        mockHelpMenu = mock(HelpMenu.class);
        helpState = new HelpState(mockHelpMenu);
    }

    @Test
    void testGetView() throws IOException {
        View<HelpMenu> view = helpState.getView();
        assertNotNull(view);
        assertTrue(view instanceof HelpMenuView);
        assertEquals(mockHelpMenu, view.getModel());
    }

    @Test
    void testGetController() {
        Controller<HelpMenu> controller = helpState.getController();
        assertNotNull(controller);
        assertTrue(controller instanceof HelpController);
        assertEquals(mockHelpMenu, controller.getModel());
    }

    @Test
    void testGetModel() {
        assertEquals(mockHelpMenu, helpState.getModel());
    }
}