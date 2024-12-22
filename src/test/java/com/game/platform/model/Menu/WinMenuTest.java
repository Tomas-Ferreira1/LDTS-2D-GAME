package com.game.platform.model.Menu;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class WinMenuTest {
    private WinMenu winMenu;

    @BeforeEach
    public void setUp(){
        winMenu = new WinMenu();
    }

    @Test
    public void testInitialState(){
        assertEquals(2, winMenu.getNumberEntries());
        assertEquals("██████\n██████\n██████\n██████", winMenu.getEntry(0));
        assertTrue(winMenu.isSelectedStart());
        assertFalse(winMenu.isSelectedExit());
    }

    @Test
    public void testNextEntry(){
        winMenu.nextEntry();
        assertTrue(winMenu.isSelectedExit());
        winMenu.nextEntry();
        assertTrue(winMenu.isSelectedStart());
    }

    @Test
    public void testPreviousEntry(){
        winMenu.nextEntry();
        winMenu.previousEntry();
        assertTrue(winMenu.isSelectedStart());
        winMenu.previousEntry();
        assertTrue(winMenu.isSelectedExit());
    }

    @Test
    public void testGetEntry(){
        assertEquals("██████\n██████\n██████\n██████", winMenu.getEntry(0));
        assertEquals("██████\n██████\n██████\n██████", winMenu.getEntry(1));
    }

    @Test
    public void testIsSelectedStart() {
        assertTrue(winMenu.isSelectedStart());
    }

    @Test
    public void testIsSelectedExit() {
        winMenu.nextEntry();
        assertTrue(winMenu.isSelectedExit());
    }
}
