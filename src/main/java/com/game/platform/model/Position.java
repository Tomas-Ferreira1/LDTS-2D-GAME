package com.game.platform.model;

import java.util.Objects;

public class Position {

    private final int x;
    private final int y;

    public Position(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public Position goLeft() {return new Position(x - 1, y);}

    public Position goRight() {
        return new Position(x + 1, y);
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

    public boolean colision(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Position position = (Position) o;
        return x == position.x && y == position.y;
    }
}
