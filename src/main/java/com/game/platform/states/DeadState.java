package com.game.platform.states;

import com.game.platform.controller.Controller;
import com.game.platform.controller.menu.DeadController;
import com.game.platform.controller.menu.WinController;
import com.game.platform.model.Menu.DeadMenu;
import com.game.platform.model.Menu.WinMenu;
import com.game.platform.view.Menu.DeadMenuView;
import com.game.platform.view.Menu.WinMenuVIew;
import com.game.platform.view.View;

import java.io.IOException;

public class DeadState extends State<DeadMenu> {

    public DeadState(DeadMenu model) throws IOException {
        super(model);
    }

    public View<DeadMenu> getView() throws IOException {
        return new DeadMenuView(getModel());
    }

    public Controller<DeadMenu> getController() {
        return new DeadController(getModel());
    }
}
