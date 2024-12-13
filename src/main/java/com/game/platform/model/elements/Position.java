package com.game.platform.model.elements;

public class Position {

    private int x;
    private int y;

    public Position(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public Position goLeft() {return new Position(x - 1, y);}

    public Position goRight(int velocityX) {
        return new Position(x + velocityX, y);
    }

    public Position goUp() {
        return new Position(x, y - 1);
    }

    public Position goDown() {
        return new Position(x, y + 1);
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public boolean collision(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Position position = (Position) o;
        return x == position.x && y == position.y;
    }
}
