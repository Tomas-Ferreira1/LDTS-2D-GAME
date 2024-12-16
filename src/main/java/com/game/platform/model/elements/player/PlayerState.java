package com.game.platform.model.elements.player;

import com.game.platform.model.Arena.Arena;
import com.game.platform.model.Menu.Menu;
import com.game.platform.model.elements.CollisionBox;
import com.game.platform.model.elements.Position;
import com.game.platform.model.elements.Vector;
import com.game.platform.model.elements.fixed.collectable.Coin;
import com.game.platform.model.elements.fixed.collectable.Collectable;
import com.game.platform.model.elements.fixed.collectable.Flag;
import com.game.platform.model.elements.fixed.collectable.Shield;
import com.game.platform.states.MenuState;
import com.game.platform.Application;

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

    protected Vector applyCollisions(Vector velocity, Arena arena) {
        double x = player.getPosition().getX();
        double y = player.getPosition().getY();
        double vx = velocity.x();
        double vy = velocity.y();

        CollisionBox playerBox = player.getCollisionBox();

        while (vy > 0) { // Down
            CollisionBox boxBelow = new CollisionBox(
                    new Position((int) x, (int) (y + vy)),
                    playerBox.getWidth(),
                    playerBox.getHeight()
            );
            if (!arena.isEmpty(boxBelow)) {
                vy = Math.max(vy - 1, 0);
            } else {
                handleCollision(boxBelow, arena);
                break;
            }
        }

        while (vy < 0) { // Up
            CollisionBox boxAbove = new CollisionBox(
                    new Position((int) x, (int) (y + vy)),
                    playerBox.getWidth(),
                    playerBox.getHeight()
            );
            if (!arena.isEmpty(boxAbove)) {
                vy = Math.min(vy + 1, 0);
            } else {
                handleCollision(boxAbove, arena);
                break;
            }
        }

        while (vx > 0) { // Right
            CollisionBox boxRight = new CollisionBox(
                    new Position((int) (x + vx), (int) y),
                    playerBox.getWidth(),
                    playerBox.getHeight()
            );
            if (!arena.isEmpty(boxRight)) {
                vx = Math.max(vx - 1, 0);
            } else {
                handleCollision(boxRight, arena);
                break;
            }
        }

        while (vx < 0) { // Left
            CollisionBox boxLeft = new CollisionBox(
                    new Position((int) (x + vx), (int) y),
                    playerBox.getWidth(),
                    playerBox.getHeight()
            );
            if (!arena.isEmpty(boxLeft)) {
                vx = Math.min(vx + 1, 0);
            } else {
                handleCollision(boxLeft, arena);
                break;
            }
        }

        return new Vector(vx, vy);
    }

    private void handleCollision(CollisionBox box, Arena arena) {
        if (arena.isEnemy(box)) {
            if (!player.isCooldownActive()) {
                player.decreaseLives();
            }
        } else if (arena.isFixedEnemy(box)) {
            player.setLives(0);
        } else if (arena.isCollectable(box)) {
            Collectable collectable = arena.getCollectableAt(box);
            if (collectable instanceof Coin) {
                arena.plus_number_collected();
                Application.getInstance().updatePlayerStats(arena.getNumber_collected(), player.getLives());
            } else if (collectable instanceof Shield) {
                player.increaseLives();
            } else if (collectable instanceof Flag) {
                player.putIsFinal();
            }
            collectable.collect();
            arena.removeCollectable(box);
        }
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
        if (Math.abs(getPlayer().getVelocity().x()) >= WalkingState.MIN_VELOCITY)
            return new WalkingState(getPlayer());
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
}
