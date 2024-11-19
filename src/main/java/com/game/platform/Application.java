package com.game.platform;

import com.game.platform.GUI.LanternaGUI;
import com.game.platform.model.Menu.Menu;
import com.game.platform.states.MenuState;
import com.game.platform.states.State;

import java.io.IOException;

public class Application {
    private final LanternaGUI lanternaGUI;
    private State state;

    public Application() throws IOException {
        this.lanternaGUI = new LanternaGUI(150,40);
        this.state = new MenuState(new Menu());
    }

    public static void main(String[] args) throws IOException {
        new Application().gameLoop();
    }

    private void gameLoop() throws IOException {
        int FPS = 10;
        int frameTime = 1000/FPS;

        while (this.state != null){
            long startTime = System.currentTimeMillis();

            state.step(this, lanternaGUI, startTime);

            long elapsedTime = System.currentTimeMillis() - startTime;
            long sleepTime = frameTime - elapsedTime;

            try {
                if (sleepTime > 0) Thread.sleep(sleepTime);
            } catch (InterruptedException e) {
            }
        }
        lanternaGUI.close();
    }

    public void setState(State state) {
        this.state = state;
    }
}
