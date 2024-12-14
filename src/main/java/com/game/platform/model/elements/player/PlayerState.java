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

    protected Vector applyCollisions(Vector velocity, Arena arena) {
        double x = player.getPosition().getX();
        double y = player.getPosition().getY();
        double vx = velocity.x();
        double vy = velocity.y();

        CollisionBox playerBox = player.getCollisionBox();

        // Gerir colisões verticais (cima/baixo)
        while (vy > 0) { // A descer
            CollisionBox boxBelow = new CollisionBox(
                    new Position((int) x, (int) (y + vy)),
                    playerBox.getWidth(),
                    playerBox.getHeight()
            );
            if (!arena.isEmpty(boxBelow)) {
                vy = Math.max(vy - 1, 0);
            } else {
                break;
            }
        }

        while (vy < 0) { // A subir
            CollisionBox boxAbove = new CollisionBox(
                    new Position((int) x, (int) (y + vy)),
                    playerBox.getWidth(),
                    playerBox.getHeight()
            );
            if (!arena.isEmpty(boxAbove)) {
                vy = Math.min(vy + 1, 0);
            } else {
                break;
            }
        }

        // Gerir colisões horizontais (esquerda/direita)
        while (vx > 0) { // A mover para a direita
            CollisionBox boxRight = new CollisionBox(
                    new Position((int) (x + vx), (int) y),
                    playerBox.getWidth(),
                    playerBox.getHeight()
            );
            if (!arena.isEmpty(boxRight)) {
                vx = Math.max(vx - 1, 0);
            } else {
                break;
            }
        }

        while (vx < 0) { // A mover para a esquerda
            CollisionBox boxLeft = new CollisionBox(
                    new Position((int) (x + vx), (int) y),
                    playerBox.getWidth(),
                    playerBox.getHeight()
            );
            if (!arena.isEmpty(boxLeft)) {
                vx = Math.min(vx + 1, 0);
            } else {
                break;
            }
        }

        return new Vector(vx, vy);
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
}
