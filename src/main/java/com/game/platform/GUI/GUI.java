package com.game.platform.GUI;


import com.game.platform.model.elements.Position;
import com.googlecode.lanterna.graphics.TextGraphics;

import java.io.IOException;

public interface GUI {
    void drawEnemy(Position position);

    void drawCoin(Position position);

    void drawPlayer(Position position);

    void drawWall(Position position);

    void drawText(Position position, String s, String hashtag);

    enum Action {UP, RIGHT, DOWN, LEFT, NONE, QUIT, SELECT, PASS}

    Action getAction() throws IOException;

    void clear();

    void refresh() throws IOException;

    void close() throws IOException;

    TextGraphics getTextGraphics();
}
