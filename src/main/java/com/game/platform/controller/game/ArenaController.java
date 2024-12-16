package com.game.platform.controller.game;

import com.game.platform.Application;
import com.game.platform.GUI.GUI;
import com.game.platform.model.Arena.Arena;
import com.game.platform.model.Menu.DeadMenu;
import com.game.platform.model.Menu.Menu;
import com.game.platform.model.Menu.WinMenu;
import com.game.platform.states.DeadState;
import com.game.platform.states.MenuState;
import com.game.platform.states.WinState;

import java.io.IOException;

public class ArenaController extends GameController{

    private final PlayerController playerController;
    private final EnemyController enemyController;

    public ArenaController(Arena arena){
        super(arena);
        this.playerController = new PlayerController(arena);
        this.enemyController = new EnemyController(arena);
    }

    @Override
    public void step(Application application, GUI.Action action, long time) throws IOException {
        if(action == GUI.Action.QUIT){
            application.resetMap();
            application.setState(new MenuState((new Menu())));
        }
        if(getModel().getPlayer().getLives() <= 0){
            application.resetMap();
            application.setState(new DeadState(new DeadMenu()));
        }
        if(getModel().getPlayer().isFinal()){
            application.setState(new WinState(new WinMenu()));
        }
        else{
            playerController.step(application, action, time);
            enemyController.step(application, action, time);

            /*getModel().update();*/
        }
    }
}
