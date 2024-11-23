package com.game.platform.model.elements;

public class Element {
    private CollisionBox collisionBox;
    private Position position;

    public Element(int x, int y){
        this.position =  new Position(x,y);
        this.collisionBox = new CollisionBox(this.position,50,50);
    }

    public Position getPosition(){return this.position;}

    public void setPosition(Position position) {
        this.position = position;
    }

    public void moveElement(Position newPosition){
        this.collisionBox.setPosition(newPosition);
    }

    public boolean checkCollision(Element element){
        return this.collisionBox.collidesWith(element.getCollisionBox());
    }

    public CollisionBox getCollisionBox() {
        return collisionBox;
    }
}
