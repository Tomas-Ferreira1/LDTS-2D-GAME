package com.game.platform.model.elements.fixed.walls;

import com.game.platform.model.elements.fixed.Fixed;

import java.io.IOException;

public abstract class Walls extends Fixed {

    public Walls(int x, int y) throws IOException {super(x, y);}

    public Walls(int x, int y, int width, int height) throws IOException {super(x, y, width, height);}

    public abstract String getSpritePath();
}
