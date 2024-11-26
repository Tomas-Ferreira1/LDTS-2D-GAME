package com.game.platform.view.game;

import com.game.platform.GUI.GUI;
import com.game.platform.model.elements.Element;

import java.io.IOException;

public interface ElementView <T extends Element> {
    void draw(T element, GUI gui) throws IOException;
}
