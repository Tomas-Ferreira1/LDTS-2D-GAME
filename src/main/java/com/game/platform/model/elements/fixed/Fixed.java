package com.game.platform.model.elements.fixed;

import com.game.platform.model.elements.Element;

import java.io.IOException;

public abstract class Fixed extends Element {
    public Fixed(int x, int y) {super(x, y);}

    public Fixed(int x, int y, int width, int height) throws IOException {super(x, y, width, height);}

    public abstract String getSpritePath();
}
