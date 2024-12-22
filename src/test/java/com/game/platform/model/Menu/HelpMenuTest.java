package com.game.platform.model.Menu;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class HelpMenuTest {
    private HelpMenu helpMenu;

    @BeforeEach
    public void setUp(){
        helpMenu = new HelpMenu();
    }

    @Test
    public void testInitialState(){
        assertEquals(1, helpMenu.getNumberEntries());
        assertEquals("██████\n██████\n██████\n██████", helpMenu.getEntry(0));
        assertTrue(helpMenu.isSelectedExit());
    }

    @Test
    public void testNextEntry(){
        helpMenu.nextEntry();
        assertTrue(helpMenu.isSelectedExit());
        helpMenu.nextEntry();
        assertTrue(helpMenu.isSelectedExit());
    }

    @Test
    public void testPreviousEntry(){
        helpMenu.previousEntry();
        assertTrue(helpMenu.isSelectedExit());
    }

    @Test
    public void testGetEntry(){
        assertEquals("██████\n██████\n██████\n██████", helpMenu.getEntry(0));
    }

    @Test
    public void testIsSelectedExit() {
        assertTrue(helpMenu.isSelectedExit());
    }
}
