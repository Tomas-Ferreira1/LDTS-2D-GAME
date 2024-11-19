package com.game.platform.controller.game;

import com.game.platform.controller.Controller;
import com.game.platform.model.Arena.Arena;

public abstract class GameController extends Controller<Arena> {
    public GameController(Arena arena){
        super(arena);
    }
}
