package com.game.platform.model.elements.fixed.collectable;

import com.game.platform.model.elements.fixed.Fixed;

import java.io.IOException;

public abstract class Collectable extends Fixed {

    private boolean collected;

    public Collectable(int x, int y) {super(x, y); this.collected = false;}

    public Collectable(int x, int y, int width, int height) throws IOException {super(x, y, width, height); this.collected = false;}

    public boolean isCollected() {
        return collected;
    }

    public void collect() {
        this.collected = true;
    }

    public abstract String getSpritePath();
}
