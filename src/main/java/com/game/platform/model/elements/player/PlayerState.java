package com.game.platform.model.elements.player;

import com.game.platform.model.Arena.Arena;
import com.game.platform.model.elements.CollisionBox;
import com.game.platform.model.elements.Position;
import com.game.platform.model.elements.Vector;

public abstract class PlayerState {
    private Player player;

    public PlayerState(Player player){
        this.player = player;
    }

    public Player getPlayer() {
        return player;
    }

    public Vector movePlayerLeft() {
        Vector newVelocity = new Vector(
                player.getVelocity().x() - player.getAccelarationX(),
                player.getVelocity().y()
        );
        return updateVelocity(newVelocity);
    }

    public Vector movePlayerRight() {
        Vector newVelocity = new Vector(
                player.getVelocity().x() + player.getAccelarationX(),
                player.getVelocity().y()
        );
        return updateVelocity(newVelocity);
    }

    public Position handleCollisions(Position newPosition, Arena arena) {
        CollisionBox newCollisionBox = new CollisionBox(
                newPosition,
                player.getCollisionBox().getWidth(),
                player.getCollisionBox().getHeight()
        );

        double x = newPosition.getX();
        double y = newPosition.getY();

        while (!arena.isEmpty(newCollisionBox) && y > player.getPosition().getY()) {
            y--;
            newCollisionBox = new CollisionBox(new Position((int)x, (int)y), player.getCollisionBox().getWidth(), player.getCollisionBox().getHeight());
        }
        while (!arena.isEmpty(newCollisionBox) && y < player.getPosition().getY()) {
            y++;
            newCollisionBox = new CollisionBox(new Position((int)x, (int)y), player.getCollisionBox().getWidth(), player.getCollisionBox().getHeight());
        }
        while (!arena.isEmpty(newCollisionBox) && x < player.getPosition().getX()) {
            x++;
            newCollisionBox = new CollisionBox(new Position((int)x, (int)y), player.getCollisionBox().getWidth(), player.getCollisionBox().getHeight());
        }
        while (!arena.isEmpty(newCollisionBox) && x > player.getPosition().getX()) {
            x--;
            newCollisionBox = new CollisionBox(new Position((int)x, (int)y), player.getCollisionBox().getWidth(), player.getCollisionBox().getHeight());
        }
        return new Position((int)x, (int)y);
    }

    protected Vector limitVelocity(Vector velocity) {
        double vx = Math.min(player.getMaxVelocityX(), Math.max(-player.getMaxVelocityX(), velocity.x()));
        double vy = Math.min(player.getMaxVelocityY(), velocity.y());
        if (Math.abs(vx) < 0.2)
            vx = 0;
        return new Vector(vx, vy);
    }

    protected PlayerState getNextGroundState() {
        if (Math.abs(getPlayer().getVelocity().x()) >= RunningState.MIN_VELOCITY)
            return new RunningState(getPlayer());
        /*if (Math.abs(getPlayer().getVelocity().x()) >= WalkingState.MIN_VELOCITY)
            return new WalkingState(getPlayer());*/
        return new GroundState(getPlayer());
    }

    protected PlayerState getNextOnAirState() {
        if (getPlayer().getVelocity().y() < 0)
            return new JumpingState(getPlayer());
        return new FallingState(getPlayer());
    }

    public abstract Vector updateVelocity(Vector velocity);
    public abstract Vector jump();
    public abstract PlayerState getNextState();
    public abstract void handle(Player player, Arena arena);
}
