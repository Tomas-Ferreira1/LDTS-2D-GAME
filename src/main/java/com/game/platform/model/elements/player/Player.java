package com.game.platform.model.elements.player;

import com.game.platform.model.Arena.Arena;
import com.game.platform.model.elements.CollisionBox;
import com.game.platform.model.elements.Element;
import com.game.platform.model.elements.Position;
import com.game.platform.model.elements.Vector;

import java.io.IOException;

public class Player extends Element {
    private int lives = 1;
    private PlayerState currentState;

    private Vector velocity;
    private final Vector maxVelocity;
    private final Vector accelaration;
    private boolean isFacingRight;
    private boolean isFinal;
    private Arena arena;
    private long lastCollisionTime = 0;
    private static final long COLLISION_COOLDOWN = 2000;


    public Player(int x, int y, Arena arena) {
        super(x, y);
        this.velocity = new Vector(0,0);
        this.maxVelocity = new Vector(2,3);
        this.accelaration = new Vector(1,3);
        this.isFacingRight = true;
        this.isFinal = false;
        this.currentState = new GroundState(this);
    }

    public Player(int x, int y, int width, int height, Arena arena) throws IOException {
        super(x, y, width, height);
        this.velocity = new Vector(0,0);
        this.maxVelocity = new Vector(3,3);
        this.accelaration = new Vector(0.8,3);
        this.arena = arena;
        this.currentState = new GroundState(this);
        this.isFacingRight = true;
    }

    public Arena getArena() {
        return arena;
    }

    public void decreaseLives() {
        long currentTime = System.currentTimeMillis();
        if (currentTime - lastCollisionTime >= COLLISION_COOLDOWN) {
            this.lives--;
            lastCollisionTime = currentTime;
        }
    }

    public boolean isCooldownActive() {
        return System.currentTimeMillis() - lastCollisionTime < COLLISION_COOLDOWN;
    }

    public void increaseLives() {
        this.lives++;
    }

    public int getLives() {
        return this.lives;
    }

    public void setState(PlayerState state) {
        this.currentState = state;
    }

    /*public void update(Arena arena) {
        this.currentState.handle(this, arena);
    }*/

    public boolean isJumping() {
        return this.currentState instanceof JumpingState;
    }

    public PlayerState getCurrentState() {
        return currentState;
    }

    //Não é usado
    public void move(Position newPosition, Arena arena) {
        CollisionBox newCollisionBox = new CollisionBox(
                newPosition,
                this.getCollisionBox().getWidth(),
                this.getCollisionBox().getHeight()
        );

        if (arena.isEmpty(newCollisionBox)) {
            if (arena.isEnemy(newCollisionBox)) {
                decreaseLives();
            }
            if (arena.isShield(newCollisionBox)){
                increaseLives();
                arena.erase(newCollisionBox);
            }
            if (arena.isCollectable(newCollisionBox)) {
                arena.collect(newCollisionBox);
            }
            this.setPosition(newPosition);
        }
    }

    public Vector getVelocity() {
        return velocity;
    }

    public void setVelocity(Vector velocity) {
        this.velocity = velocity;
    }

    public boolean isFacingRight() {
        return isFacingRight;
    }

    public boolean isFinal() { return isFinal;}

    public boolean putIsFinal() { return this.isFinal = true;}

    public void putFacingRight(boolean isFacingRight){
        this.isFacingRight = isFacingRight;
    }

    public double getAccelarationX(){
        return accelaration.x();
    }

    public double getAccelarationY(){
        return accelaration.y();
    }

    public double getMaxVelocityX(){
        return maxVelocity.x();
    }

    public double getMaxVelocityY(){
        return maxVelocity.y();
    }

    public Position updatePosition(){
        return new Position(getPosition().getX() + (int) velocity.x(), getPosition().getY() + (int) velocity.y());
    }

    public boolean isOnGround() {
        Position currentPosition = getPosition();

        CollisionBox boxBelow = new CollisionBox(
                new Position(
                        currentPosition.getX(),
                        currentPosition.getY() + 1
                ),
                getCollisionBox().getWidth(),
                getCollisionBox().getHeight()
        );

        return !arena.isEmpty(boxBelow);
    }

    public Vector jump() {
        return currentState.jump();
    }

    public Vector moveLeft() {
        return currentState.movePlayerLeft();
    }

    public Vector moveRight() {
        return currentState.movePlayerRight();
    }

    public Vector updateVelocity() {
        return currentState.updateVelocity(velocity);
    }

    public PlayerState getNextState() {
        return currentState.getNextState();
    }

    public String getAnimation() {
        if (currentState instanceof JumpingState) {
            return "jumping"; // Animação de pulo
        } else if (currentState instanceof FallingState) {
            return "falling"; // Animação de queda
        } else if (currentState instanceof RunningState) {
            return "running"; // Animação de corrida
        } else {
            return "idle"; // Animação de ocioso
        }
    }

    public void setLives(int lives) {
        this.lives = lives;
    }
}
