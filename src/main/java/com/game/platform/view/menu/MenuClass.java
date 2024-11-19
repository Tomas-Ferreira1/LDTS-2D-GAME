package com.game.platform.view.menu;

import com.game.platform.GUI.GUI;
import com.game.platform.model.Menu.Menu;
import com.game.platform.model.elements.Position;
import com.game.platform.view.View;

public class MenuClass extends View<Menu> {


    public MenuClass(Menu model) {
        super(model);
    }

    @Override
    protected void drawElements(GUI gui) {
        for (int i = 0; i < getModel().getNumberEntries(); i++)
            gui.drawText(new Position(5, 7 + i), getModel().getEntry(i), getModel().isSelected(i) ? "#FFD700" : "#FFFFFF");
    }
}

