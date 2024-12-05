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
        assertEquals(2, menu.getNumberEntries());
        assertEquals("Start", menu.getEntry(0));
        assertTrue(menu.isSelectedStart());
        assertFalse(menu.isSelectedExit());
    }

    @Test
    public void testNextEntry(){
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
        assertEquals("Start", menu.getEntry(0));
        assertEquals("Exit", menu.getEntry(1));
    }

    @Test
    public void testIsSelectedStart() {
        assertTrue(menu.isSelectedStart());
    }

    @Test
    public void testIsSelectedExit() {
        menu.nextEntry();
        assertTrue(menu.isSelectedExit());
    }
}
