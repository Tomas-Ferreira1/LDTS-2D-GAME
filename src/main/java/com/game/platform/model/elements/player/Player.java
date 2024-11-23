package com.game.platform.model.elements.player;

import com.game.platform.model.elements.Element;

import java.io.IOException;

public class Player extends Element {
    private int lives = 3;

    public Player(int x, int y) {super(x, y);}

    public Player(int x, int y, int width, int height) throws IOException {super(x, y, width, height);}

    public void decreaseLives(){
        this.lives--;
    }

    public void increaseLives(){
        this.lives++;
    }

    public int getLives(){
        return this.lives;
    }
}
