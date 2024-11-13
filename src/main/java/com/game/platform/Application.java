package com.game.platform;

import com.game.platform.view.GameView;
import com.game.platform.controller.GameController;

public class Application {
    public static void main(String[] args) {
        GameView gameView = new GameView();
        GameController gameController = new GameController(gameView);

        gameController.startGame();
    }
}
