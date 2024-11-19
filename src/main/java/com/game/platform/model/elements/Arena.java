package com.game.platform.model.elements;

import com.game.platform.model.Map;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;

import java.util.List;

public class Arena {
    private int width;
    private int height;
    private Player player;
    private Monster monster;
    private Map map;
    private List<Walls> walls;

    public Arena(int width, int height, Player player, Monster monster, List<Walls> walls){
        this.width = width;
        this.height = height;
        this.player = player;
        this.monster = monster;
        this.walls = walls;
        this.map = new Map("src/main/resources/Maps/map1.txt",player,walls);
    }

    public Player getPlayer(){
        return player;
    }
    public Map getMap(){
        return map;
    }
    public int getWidth(){
        return width;
    }

    public void draw(TextGraphics graphics){
        graphics.setBackgroundColor(TextColor.Factory.fromString("#87CEEB"));
        graphics.fillRectangle(new TerminalPosition(0,0), new TerminalSize(width, height), ' ');
        player.draw(graphics);
        monster.draw(graphics);

        for(Walls wall : this.walls){
            wall.draw(graphics);
        }
    }


}
