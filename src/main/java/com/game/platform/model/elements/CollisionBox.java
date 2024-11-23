package com.game.platform.model.elements;

public class CollisionBox {
    private Position position;
    private int width;
    private int height;

    public CollisionBox(Position position, int width, int height){
        this.position = position;
        this.width = width;
        this.height = height;
    }

    private boolean collidesWith(CollisionBox collisionBox){
        return this.position.getX() < collisionBox.position.getX() + collisionBox.width &&
                this.position.getX() + this.width > collisionBox.position.getX() &&
                this.position.getY() < collisionBox.position.getY() + collisionBox.height &&
                this.position.getY() + this.height > collisionBox.position.getY();
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }
}
