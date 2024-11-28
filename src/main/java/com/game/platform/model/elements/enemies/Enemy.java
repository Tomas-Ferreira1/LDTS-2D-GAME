package com.game.platform.model.elements.enemies;

import com.game.platform.model.elements.Element;

import java.io.IOException;

public abstract class Enemy extends Element {
    private String sideMovement;

    public Enemy(int x, int y){super(x, y);}

    public Enemy(int x, int y, int width, int height) throws IOException {super(x, y, width, height);}

    public String getSideMovement() {
        return sideMovement;
    }

    public void setSideMovementLeft() {
        this.sideMovement = "left";
    }

    public void setSideMovementRight() {
        this.sideMovement = "right";
    }

    public void changeSideMovement(){
        if(this.sideMovement == "left"){
            this.sideMovement = "right";
        }else{
            this.sideMovement = "left";
        }
    }

    public abstract String getSpritePath();
}
