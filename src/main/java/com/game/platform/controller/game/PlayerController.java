package com.game.platform.controller.game;

import com.game.platform.Application;
import com.game.platform.GUI.GUI;
import com.game.platform.model.Arena.Arena;
import com.game.platform.model.Arena.LoadMapArena;
import com.game.platform.model.elements.CollisionBox;
import com.game.platform.model.elements.Position;
import com.game.platform.model.elements.fixed.background.Portal;
import com.game.platform.model.elements.player.Player;
import com.game.platform.model.elements.player.GroundState;
import com.game.platform.model.elements.player.JumpingState;
import com.game.platform.states.GameState;

import java.io.IOException;

public class PlayerController extends GameController {

    public PlayerController(Arena arena) {
        super(arena);
    }

    @Override
    public void step(Application application, GUI.Action action, long time) throws IOException {
        Player player = getModel().getPlayer();

        if (action == GUI.Action.UP) {
            player.setVelocity(player.jump());
        }
        else if (action == GUI.Action.RIGHT) {
            player.setVelocity(player.moveRight());
            player.putFacingRight(true);
        } else if (action == GUI.Action.LEFT) {
            player.setVelocity(player.moveLeft());
            player.putFacingRight(false);
        }else{
            player.setVelocity(player.updateVelocity());
        }
        player.setPosition(player.updatePosition());
        player.setState(player.getNextState());

        if(player.getCurrentState() == null){
            player.setState(new GroundState(player));
        }

        if (action == GUI.Action.PASS) {
            CollisionBox playerCollisionBox = player.getCollisionBox();

            for (Portal portal : getModel().getPortals()) {
                if (playerCollisionBox.collidesWith(portal.getCollisionBox())) {
                    application.increaseMap();
                    break;
                }
            }
        }

    }

}
