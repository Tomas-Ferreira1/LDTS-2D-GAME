package com.game.platform.view.Menu;

import com.game.platform.GUI.GUI;
import com.game.platform.model.Menu.DeadMenu;
import com.game.platform.model.Menu.WinMenu;
import com.game.platform.model.elements.Position;
import com.game.platform.view.View;

public class DeadMenuView extends View<DeadMenu> {

    public DeadMenuView(DeadMenu deadMenu) {
        super(deadMenu);
    }

    @Override
    public void drawElements(GUI gui) {
        gui.drawText(new Position(75, 5), "SE FODEU!!", "#FFFFFF");

        for (int i = 0; i < getModel().getNumberEntries(); i++)
            gui.drawText(new Position(75, 7 + i), getModel().getEntry(i), getModel().isSelected(i) ? "#FFD700" : "#FFFFFF");
    }
}
