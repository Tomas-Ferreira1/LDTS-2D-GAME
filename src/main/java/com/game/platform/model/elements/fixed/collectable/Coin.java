package com.game.platform.model.elements.fixed.collectable;

import com.game.platform.model.elements.fixed.Fixed;

import java.io.IOException;

public class Coin extends Collectable {

    public Coin(int x, int y) {super(x, y);}

    public Coin(int x, int y, int width, int height) throws IOException {super(x, y, width, height);}

}



