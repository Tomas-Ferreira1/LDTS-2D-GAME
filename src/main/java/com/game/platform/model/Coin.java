package com.game.platform.model;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;

public class Coin {
    private int x;
    private int y;
    private boolean collected;

    public Coin(int startX, int startY){
        this.x = startX;
        this.y = startY;
        this.collected = false;
    }

    public int getX() { return x; }

    public int getY() { return y; }

    public boolean isCollected() { return collected; }

    public void collect() {
        this.collected = true;
    }

    public void draw(TextGraphics graphics){
        if (!collected) {
            graphics.setForegroundColor(TextColor.Factory.fromString("#FFD700"));
            graphics.putString(new TerminalPosition(x, y), "o");
        }
    }
}



