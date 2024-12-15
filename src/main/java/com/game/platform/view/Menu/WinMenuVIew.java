package com.game.platform.view.Menu;

import com.game.platform.GUI.GUI;
import com.game.platform.model.Menu.Menu;
import com.game.platform.model.Menu.WinMenu;
import com.game.platform.model.elements.Position;
import com.game.platform.view.View;

public class WinMenuVIew extends View<WinMenu> {

    public WinMenuVIew(WinMenu winMenu) {
        super(winMenu);
    }

    @Override
    public void drawElements(GUI gui) {
        gui.drawText(new Position(75, 5), "You Win!!", "#FFFFFF");

        for (int i = 0; i < getModel().getNumberEntries(); i++)
            gui.drawText(new Position(75, 7 + i), getModel().getEntry(i), getModel().isSelected(i) ? "#FFD700" : "#FFFFFF");
    }
}
