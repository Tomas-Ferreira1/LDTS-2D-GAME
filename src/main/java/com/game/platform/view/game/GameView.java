package com.game.platform.view.game;

import com.game.platform.GUI.GUI;
import com.game.platform.model.Arena.Arena;
import com.game.platform.view.View;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.terminal.Terminal;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.screen.Screen;

import java.io.IOException;

public class GameView extends View<Arena> {

    public GameView(Arena arena) {super(arena);}

    @Override
    protected void drawElements(GUI gui) {

    }

}

