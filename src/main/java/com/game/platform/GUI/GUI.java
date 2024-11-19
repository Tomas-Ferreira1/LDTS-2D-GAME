package com.game.platform.GUI;


import java.io.IOException;

public interface GUI {
    enum Action {UP, RIGHT, DOWN, LEFT, NONE, QUIT, SELECT}

    Action getAction() throws IOException;

    void clear();

    void refresh() throws IOException;

    void close() throws IOException;
}
