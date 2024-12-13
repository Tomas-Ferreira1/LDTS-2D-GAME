package com.game.platform.controller.game;

import com.game.platform.Application;
import com.game.platform.GUI.GUI;
import com.game.platform.model.Arena.Arena;
import com.game.platform.model.elements.Position;
import com.game.platform.model.elements.player.Player;
import com.game.platform.model.elements.player.GroundState;
import com.game.platform.model.elements.player.JumpingState;

import java.io.IOException;

public class PlayerController extends GameController {

    public PlayerController(Arena arena) {
        super(arena);
    }

    @Override
    public void step(Application application, GUI.Action action, long time) throws IOException {
        if (action == GUI.Action.UP) movePlayerUp();
        if (action == GUI.Action.RIGHT) {
            getModel().getPlayer().startRunning(true); // Inicia corrida para a direita
        } else if (action == GUI.Action.LEFT) {
            getModel().getPlayer().startRunning(false); // Inicia corrida para a esquerda
        } else {
            getModel().getPlayer().stopRunning(); // Para de correr se não estiver pressionando esquerda/direita
        }
        if (action == GUI.Action.DOWN) movePlayerDown();
    }

    private void movePlayerDown() {
        Player player = getModel().getPlayer();
        Position newPos = player.getPosition().goDown();
        player.move(newPos, getModel());
    }

    private void movePlayerUp() {
        Player player = getModel().getPlayer();
        if (player.getCurrentState() instanceof GroundState) {
            player.setState(new JumpingState());
        }
    }
}
