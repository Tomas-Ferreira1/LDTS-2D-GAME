package com.game.platform.model;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;

public class Arena {
    private int width;
    private int height;
    private Player player;
    private Monster monster;

    public Arena(int width, int height, Player player, Monster monster){
        this.width = width;
        this.height = height;
        this.player = player;
        this.monster = monster;
    }

    public Player getPlayer(){
        return player;
    }

    public void draw(TextGraphics graphics){
        graphics.setBackgroundColor(TextColor.Factory.fromString("#87CEEB"));
        graphics.fillRectangle(new TerminalPosition(0,0), new TerminalSize(width, height), ' ');

        player.draw(graphics);
        monster.draw(graphics);
    }


}
