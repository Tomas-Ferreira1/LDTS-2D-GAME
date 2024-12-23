package com.game.platform.states;

import com.game.platform.controller.Controller;
import com.game.platform.controller.menu.DeadController;
import com.game.platform.model.Menu.DeadMenu;
import com.game.platform.states.DeadState;
import com.game.platform.view.Menu.DeadMenuView;
import com.game.platform.view.View;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class DeadStateTest {

    private DeadMenu mockDeadMenu;
    private DeadState deadState;

    @BeforeEach
    void setUp() throws IOException {
        mockDeadMenu = mock(DeadMenu.class);
        deadState = new DeadState(mockDeadMenu);
    }

    @Test
    void testGetView() throws IOException {
        View<DeadMenu> view = deadState.getView();
        assertNotNull(view);
        assertTrue(view instanceof DeadMenuView);
        assertEquals(mockDeadMenu, view.getModel());
    }

    @Test
    void testGetController() {
        Controller<DeadMenu> controller = deadState.getController();
        assertNotNull(controller);
        assertTrue(controller instanceof DeadController);
        assertEquals(mockDeadMenu, controller.getModel());
    }

    @Test
    void testGetModel() {
        assertEquals(mockDeadMenu, deadState.getModel());
    }
}