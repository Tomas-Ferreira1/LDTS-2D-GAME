package com.game.platform.model.elements.fixed.background;

import com.game.platform.model.elements.fixed.Fixed;

import java.io.IOException;

public abstract class Background extends Fixed {
    public Background(int x, int y) throws IOException {super(x, y);}

    public Background(int x, int y, int width, int height) throws IOException {super(x, y, width, height);}

    public abstract String getSpritePath();
}
