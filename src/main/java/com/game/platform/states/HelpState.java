package com.game.platform.states;

import com.game.platform.controller.Controller;
import com.game.platform.controller.menu.HelpController;
import com.game.platform.controller.menu.WinController;
import com.game.platform.model.Menu.HelpMenu;
import com.game.platform.model.Menu.WinMenu;
import com.game.platform.view.Menu.HelpMenuView;
import com.game.platform.view.Menu.WinMenuVIew;
import com.game.platform.view.View;

import java.io.IOException;

public class HelpState extends State<HelpMenu> {

    public HelpState(HelpMenu model) throws IOException {
        super(model);
    }

    public View<HelpMenu> getView() throws IOException {
        return new HelpMenuView(getModel());
    }

    public Controller<HelpMenu> getController() {
        return new HelpController(getModel());
    }
}

