package com.game.platform.model.elements;

import com.game.platform.view.sprites.Sprite;

import java.io.IOException;

public class Element {
    private CollisionBox collisionBox;
    private Position position;

    public Element(int x, int y){
        this.position =  new Position(x,y);
        this.collisionBox = new CollisionBox(this.position,1,1);
    }

    public Element(int x, int y, int width, int height) {
        this.position =  new Position(x,y);
        this.collisionBox = new CollisionBox(this.position,width,height);
    }

    public Position getPosition(){return this.position;}

    public void setPosition(Position position) {
        this.position = position;
        collisionBox.setPosition(position);
    }


    public CollisionBox getCollisionBox() {
        return collisionBox;
    }
}
