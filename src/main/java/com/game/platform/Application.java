package com.game.platform;

import com.game.platform.GUI.LanternaGUI;
import com.game.platform.view.GameView;
import com.game.platform.controller.GameController;

import java.io.IOException;

public class Application {
    private LanternaGUI lanternaGUI;

    public Application() throws IOException {
        this.lanternaGUI = new LanternaGUI(150,40);
    }

    public static void main(String[] args) throws IOException {
        new Application();
        /*GameView gameView = new GameView();
        GameController gameController = new GameController(gameView);

        gameController.startGame();*/
    }
}
