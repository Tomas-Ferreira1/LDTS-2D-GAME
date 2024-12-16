package com.game.platform.states;

import com.game.platform.controller.Controller;
import com.game.platform.controller.menu.MenuController;
import com.game.platform.model.Menu.Menu;
import com.game.platform.view.Menu.MenuView;
import com.game.platform.view.View;

import java.io.IOException;

public class MenuState extends State<Menu>{

    public MenuState(Menu model) throws IOException {
        super(model);
    }

    public View<Menu> getView() throws IOException {
        return new MenuView(getModel());
    }

    public Controller<Menu> getController() {
        return new MenuController(getModel());
    }

}
