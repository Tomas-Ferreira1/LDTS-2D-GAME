package com.game.platform.model;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.graphics.TextGraphics;

public class Walls {
    private int x;
    private int y;

    public Walls(int x, int y){
        this.x = x;
        this.y = y;
    }

    public void draw(TextGraphics graphics) {
        graphics.setBackgroundColor(com.googlecode.lanterna.TextColor.Factory.fromString("#A52A2A"));
        graphics.putString(new TerminalPosition(x, y), String.valueOf(' '));
    }

}
