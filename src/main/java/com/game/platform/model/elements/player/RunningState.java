package com.game.platform.model.elements.player;

import com.game.platform.model.Arena.Arena;
import com.game.platform.model.elements.Position;
import com.game.platform.model.elements.Vector;

public class RunningState extends PlayerState {
    public static final double MIN_VELOCITY = 1.5;

    public RunningState(Player player) {
        super(player);
    }

    @Override
    public Vector updateVelocity(Vector velocity) {
        Vector newVelocity = new Vector(
                velocity.x() * getPlayer().getArena().getFriction(),
                velocity.y()
        );
        return limitVelocity(applyCollisions(newVelocity, getPlayer().getArena()));
    }

    @Override
    public Vector jump() {
        Vector newVelocity = new Vector(
                getPlayer().getVelocity().x(),
                getPlayer().getVelocity().y() - getPlayer().getAccelarationY()
        );
        return updateVelocity(newVelocity);
    }

    @Override
    public PlayerState getNextState() {
        if (!getPlayer().isOnGround())
            return getNextOnAirState();
        if (Math.abs(getPlayer().getVelocity().x()) < RunningState.MIN_VELOCITY)
            return new GroundState(getPlayer());
        return this;
    }
}
