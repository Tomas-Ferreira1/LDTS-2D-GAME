package com.game.platform.model.elements.player;

import com.game.platform.model.Arena.Arena;
import com.game.platform.model.elements.Vector;

public class JumpingState extends PlayerState {

    public JumpingState(Player player) {
        super(player);
    }

    @Override
    public Vector updateVelocity(Vector velocity) {
        Vector newVelocity = new Vector(
                velocity.x() /** getPlayer().getArena().getFriction()*/,
                velocity.y() + getPlayer().getArena().getGravity()
        );
        return limitVelocity(applyCollisions(newVelocity, getPlayer().getArena()));
    }

    @Override
    public Vector jump() {
        return updateVelocity(getPlayer().getVelocity());
    }

    @Override
    public PlayerState getNextState() {
        if (getPlayer().getVelocity().y() >= 0)
            return new FallingState(getPlayer());
        return this;
    }
}
