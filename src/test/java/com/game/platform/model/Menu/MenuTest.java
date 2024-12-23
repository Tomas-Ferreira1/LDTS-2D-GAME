package com.game.platform.model.Menu;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MenuTest {
    private Menu menu;

    @BeforeEach
    public void setUp(){
        menu = new Menu();
    }

    @Test
    public void testInitialState(){
        assertEquals(3, menu.getNumberEntries());
        assertEquals("██████\n██████\n██████\n██████", menu.getEntry(0));
        assertTrue(menu.isSelectedStart());
        assertFalse(menu.isSelectedHelp());
        assertFalse(menu.isSelectedExit());
    }

    @Test
    public void testNextEntry(){
        menu.nextEntry();
        assertTrue(menu.isSelectedHelp());
        menu.nextEntry();
        assertTrue(menu.isSelectedExit());
        menu.nextEntry();
        assertTrue(menu.isSelectedStart());
    }

    @Test
    public void testPreviousEntry(){
        menu.nextEntry();
        menu.previousEntry();
        assertTrue(menu.isSelectedStart());
        menu.previousEntry();
        assertTrue(menu.isSelectedExit());
    }

    @Test
    public void testGetEntry(){
        assertEquals("██████\n██████\n██████\n██████", menu.getEntry(0));
        assertEquals("██████\n██████\n██████\n██████", menu.getEntry(1));
        assertEquals("██████\n██████\n██████\n██████", menu.getEntry(2));
    }

    @Test
    public void testIsSelectedStart() {
        assertTrue(menu.isSelectedStart());
    }

    @Test
    public void testIsSelectedExit() {
        menu.nextEntry();
        menu.nextEntry();
        assertTrue(menu.isSelectedExit());
    }
}
