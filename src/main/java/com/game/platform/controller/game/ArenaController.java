package com.game.platform.controller.game;

import com.game.platform.Application;
import com.game.platform.GUI.GUI;
import com.game.platform.model.Arena.Arena;
import com.game.platform.model.Menu.Menu;
import com.game.platform.states.MenuState;

import java.io.IOException;

public class ArenaController extends GameController{

    private final PlayerController playerController;
    private final MonsterController monsterController;

    public ArenaController(Arena arena){
        super(arena);
        this.playerController = new PlayerController(arena);
        this.monsterController = new MonsterController(arena);
    }

    @Override
    public void step(Application application, GUI.Action action, long time) throws IOException {
        if(action == GUI.Action.QUIT || getModel().getPlayer().getLives() == 0){
            application.setState(new MenuState(new Menu()));
        }
        else{
            playerController.step(application, action, time);
            monsterController.step(application, action, time);
        }
    }
}
