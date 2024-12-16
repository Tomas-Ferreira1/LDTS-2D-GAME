package com.game.platform.controller.menu;

import com.game.platform.Application;
import com.game.platform.GUI.GUI;
import com.game.platform.controller.Controller;
import com.game.platform.model.Arena.LoadMapArena;
import com.game.platform.model.Menu.HelpMenu;
import com.game.platform.model.Menu.Menu;
import com.game.platform.states.GameState;
import com.game.platform.states.HelpState;

import java.io.IOException;

public class MenuController  extends Controller<Menu> {

    public MenuController(Menu menu){
        super(menu);
    }

    @Override
    public void step(Application application, GUI.Action action, long time) throws IOException {
        switch (action) {
            case UP:
                getModel().previousEntry();
                break;
            case DOWN:
                getModel().nextEntry();
                break;
            case SELECT:
                if (getModel().isSelectedExit()) application.setState(null);
                if (getModel().isSelectedHelp()) application.setState(new HelpState(new HelpMenu()));
                if (getModel().isSelectedStart()) application.setState(new GameState(new LoadMapArena(1).criarArena()));
        }
    }
}
