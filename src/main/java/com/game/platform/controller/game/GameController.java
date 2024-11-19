package com.game.platform.controller.game;

import com.game.platform.Application;
import com.game.platform.GUI.GUI;
import com.game.platform.controller.Controller;
import com.game.platform.model.Arena;

import java.io.IOException;

public abstract class GameController extends Controller<Arena> {
    public GameController(Arena arena){
        super(arena);
    }
}
