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
        if (action == GUI.Action.RIGHT) movePlayerRight();
        if (action == GUI.Action.DOWN) movePlayerDown();
        if (action == GUI.Action.LEFT) movePlayerLeft();
    }

    private void movePlayerLeft() {
        Player player = getModel().getPlayer();
        Position newPos = player.getPosition().goLeft();
        player.move(newPos, getModel());
    }

    private void movePlayerRight() {
        Player player = getModel().getPlayer();
        Position newPos = player.getPosition().goRight();
        player.move(newPos, getModel());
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
