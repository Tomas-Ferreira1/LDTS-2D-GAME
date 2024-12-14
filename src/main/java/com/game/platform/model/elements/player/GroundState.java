package com.game.platform.model.elements.player;

import com.game.platform.model.Arena.Arena;

public class GroundState extends PlayerState {

    public GroundState(Player player){
        super(player);
    }

    /*@Override
    public void handle(Player player, Arena arena) {
        if (player.isJumping()) {
            player.setState(new JumpingState());
        }
    }*/
}
