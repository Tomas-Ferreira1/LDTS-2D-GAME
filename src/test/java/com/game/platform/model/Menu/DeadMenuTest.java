package com.game.platform.model.Menu;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DeadMenuTest {
    private DeadMenu deadMenu;

    @BeforeEach
    public void setUp(){
        deadMenu = new DeadMenu();
    }

    @Test
    public void testInitialState(){
        assertEquals(2, deadMenu.getNumberEntries());
        assertEquals("██████\n██████\n██████\n██████", deadMenu.getEntry(0));
        assertTrue(deadMenu.isSelectedStart());
        assertFalse(deadMenu.isSelectedExit());
    }

    @Test
    public void testNextEntry(){
        deadMenu.nextEntry();
        assertTrue(deadMenu.isSelectedExit());
        deadMenu.nextEntry();
        assertTrue(deadMenu.isSelectedStart());
    }

    @Test
    public void testPreviousEntry(){
        deadMenu.nextEntry();
        deadMenu.previousEntry();
        assertTrue(deadMenu.isSelectedStart());
        deadMenu.previousEntry();
        assertTrue(deadMenu.isSelectedExit());
    }

    @Test
    public void testGetEntry(){
        assertEquals("██████\n██████\n██████\n██████", deadMenu.getEntry(0));
        assertEquals("██████\n██████\n██████\n██████", deadMenu.getEntry(1));
    }

    @Test
    public void testIsSelectedStart() {
        assertTrue(deadMenu.isSelectedStart());
    }

    @Test
    public void testIsSelectedExit() {
        deadMenu.nextEntry();
        assertTrue(deadMenu.isSelectedExit());
    }
}
