package com.game.platform.states;

import com.game.platform.controller.Controller;
import com.game.platform.controller.menu.MenuController;
import com.game.platform.model.Menu.Menu;
import com.game.platform.view.Menu.MenuView;
import com.game.platform.view.View;

public class MenuState extends State<Menu>{

    public MenuState(Menu model) {
        super(model);
    }

    public View<Menu> getView() {
        return new MenuView(getModel());
    }

    public Controller<Menu> getController() {
        return new MenuController(getModel());
    }

}
