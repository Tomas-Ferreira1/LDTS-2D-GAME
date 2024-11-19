package com.game.platform.controller;

import com.game.platform.model.Arena;
import com.game.platform.model.Monster;
import com.game.platform.model.Player;
import com.game.platform.model.Walls;
import com.game.platform.view.GameView;
import com.googlecode.lanterna.input.KeyStroke;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class GameController<T>{
    private T model;

    public GameController(T model) {
        this.model = model;
    }

    public T getModel(){
        return model;
    }
}
