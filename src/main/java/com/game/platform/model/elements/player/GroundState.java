package com.game.platform.model.elements.player;

import com.game.platform.model.Arena.Arena;
import com.game.platform.model.elements.Vector;

public class GroundState extends PlayerState {

    public GroundState(Player player){
        super(player);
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
    public Vector updateVelocity(Vector velocity) {
        Vector newVelocity = new Vector(
                velocity.x() /** getPlayer().getArena().getFriction()*/,
                velocity.y()
        );
        return limitVelocity(applyCollisions(newVelocity, getPlayer().getArena()));
    }

    @Override
    public PlayerState getNextState() {
        /*if (getPlayer().getArena().isPlayerDying())
            return new DeadState(getPlayer(), 50);*/
        if (!getPlayer().isOnGround())
            return getNextOnAirState();

        /*if (Math.abs(getPlayer().getVelocity().x()) >= WalkingState.MIN_VELOCITY)
            return new WalkingState(getPlayer());*/
        return this;
    }

    /*@Override
    public void handle(Player player, Arena arena) {
        if (player.isJumping()) {
            player.setState(new JumpingState());
        }
    }*/
}
