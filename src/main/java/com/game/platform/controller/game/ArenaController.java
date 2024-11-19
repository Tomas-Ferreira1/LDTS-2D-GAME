package com.game.platform.controller.game;

import com.game.platform.Application;
import com.game.platform.GUI.GUI;
import com.game.platform.model.Arena.Arena;

import java.io.IOException;

public class ArenaController extends GameController{

    public ArenaController(Arena arena){
        super(arena);
    }

    @Override
    public void step(Application application, GUI.Action action, long time) throws IOException {
        if(action == GUI.Action.QUIT){
            System.out.println("QUIT");
            return;
        }
    }
}
