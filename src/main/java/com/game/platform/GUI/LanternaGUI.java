package com.game.platform.GUI;

import com.game.platform.model.elements.Position;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;

import java.io.IOException;

public class LanternaGUI implements GUI{
    private Screen screen;
    private int width;
    private int height;

    public LanternaGUI(int width, int height) throws IOException {
        this.width = width;
        this.height = height;
        this.screen = createTerminal();
    }

    private void setBackgroundColor(String color) {
        TextGraphics tg = screen.newTextGraphics();
        tg.setBackgroundColor(TextColor.Factory.fromString(color));
        tg.fill(' ');
    }

    private Screen createTerminal() throws IOException {
        TerminalSize terminalSize = new TerminalSize(200, 50);
        DefaultTerminalFactory terminalFactory = new DefaultTerminalFactory().setInitialTerminalSize(terminalSize);
        Terminal terminal = terminalFactory.createTerminal();

        screen = new TerminalScreen(terminal);
        screen.setCursorPosition(null);
        screen.startScreen();
        screen.doResizeIfNecessary();

        setBackgroundColor("#87CEEB");

        return screen;
    }


    private void drawCharacter(int x, int y, char c, String color) {
        TextGraphics tg = screen.newTextGraphics();
        tg.setForegroundColor(TextColor.Factory.fromString(color));
        tg.putString(x, y + 1, "" + c);
    }

    @Override
    public void drawEnemy(Position position) {
        drawCharacter(position.getX(), position.getY(), 'M', "#CC0000");
    }

    @Override
    public void drawCoin(Position position) { drawCharacter(position.getX(), position.getY(), 'C', "#FFD700");}

    @Override
    public void drawPlayer(Position position) {
        drawCharacter(position.getX(), position.getY(), 'H', "#FFD700");
    }

    @Override
    public void drawWall(Position position) {
        drawCharacter(position.getX(), position.getY(), '-', "#3333FF");
    }

    @Override
    public void drawText(Position position, String text, String color) {
        TextGraphics tg = screen.newTextGraphics();
        tg.setBackgroundColor(TextColor.Factory.fromString("#87CEEB"));
        tg.setForegroundColor(TextColor.Factory.fromString(color));
        tg.putString(position.getX(), position.getY(), text);
    }

    @Override
    public Action getAction() throws IOException {
        KeyStroke keyStroke = screen.pollInput();
        if (keyStroke == null) return Action.NONE;

        if (keyStroke.getKeyType() == KeyType.EOF) return Action.QUIT;
        if (keyStroke.getKeyType() == KeyType.Character && keyStroke.getCharacter() == 'q') return Action.QUIT;

        if (keyStroke.getKeyType() == KeyType.ArrowUp) return Action.UP;
        if (keyStroke.getKeyType() == KeyType.ArrowRight) return Action.RIGHT;
        if (keyStroke.getKeyType() == KeyType.ArrowDown) return Action.DOWN;
        if (keyStroke.getKeyType() == KeyType.ArrowLeft) return Action.LEFT;
        if (keyStroke.getKeyType() == KeyType.Character && keyStroke.getCharacter() == ' ') return Action.PASS;

        if (keyStroke.getKeyType() == KeyType.Enter) return Action.SELECT;

        return Action.NONE;
    }

    @Override
    public void clear() {
        screen.clear();
        setBackgroundColor("#87CEEB");
    }

    @Override
    public void refresh() throws IOException {
        screen.refresh();
    }

    @Override
    public void close() throws IOException {
        screen.close();
    }

    @Override
    public TextGraphics getTextGraphics(){
        return screen.newTextGraphics();
    }
}
