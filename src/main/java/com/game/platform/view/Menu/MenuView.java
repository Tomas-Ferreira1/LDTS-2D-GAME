package com.game.platform.view;

import com.game.platform.GUI.GUI;
import com.game.platform.model.Menu.Menu;
import com.game.platform.model.elements.Position;

public class MenuView extends View<Menu> {

    public MenuView(Menu menu) {
        super(menu);
    }

    @Override
    public void drawElements(GUI gui) {
        gui.drawText(new Position(5, 5), "Menu", "#FFFFFF");

        for (int i = 0; i < getModel().getNumberEntries(); i++)
            gui.drawText(new Position(5, 7 + i), getModel().getEntry(i), getModel().isSelected(i) ? "#FFD700" : "#FFFFFF");
    }
}