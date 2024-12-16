package com.game.platform.states;

import com.game.platform.controller.Controller;
import com.game.platform.controller.menu.MenuController;
import com.game.platform.controller.menu.WinController;
import com.game.platform.model.Menu.Menu;
import com.game.platform.model.Menu.WinMenu;
import com.game.platform.view.Menu.MenuView;
import com.game.platform.view.Menu.WinMenuVIew;
import com.game.platform.view.View;

import java.io.IOException;

public class WinState extends State<WinMenu>{

    public WinState(WinMenu model) throws IOException {
        super(model);
    }

    public View<WinMenu> getView() throws IOException {
        return new WinMenuVIew(getModel());
    }

    public Controller<WinMenu> getController() {
        return new WinController(getModel());
    }
}
