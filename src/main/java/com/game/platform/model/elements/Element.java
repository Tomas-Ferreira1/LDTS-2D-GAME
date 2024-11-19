package com.game.platform.model.elements;

import com.game.platform.model.Position;

public class Element {

    private Position position;

    public Element(int x, int y){this.position =  new Position(x,y);}

    public Position  getPosition(){return this.position;}

    public void setPosition(Position position) {
        this.position = position;
    }

}
