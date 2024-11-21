package com.game.platform.model.elements.player;

import com.game.platform.model.elements.Element;

public class Player extends Element {
    private int lives = 3;

    public Player(int x, int y) {super(x, y);}

    public void decreaseLives(){
        this.lives--;
    }

    public int getLives(){
        return this.lives;
    }
}
