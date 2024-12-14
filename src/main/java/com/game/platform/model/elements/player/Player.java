package com.game.platform.model.elements.player;

import com.game.platform.model.Arena.Arena;
import com.game.platform.model.elements.CollisionBox;
import com.game.platform.model.elements.Element;
import com.game.platform.model.elements.Position;
import com.game.platform.model.elements.Vector;

import java.io.IOException;

public class Player extends Element {
    private int lives = 3;
    private PlayerState currentState;

    private Vector velocity = new Vector(0,0);
    private final Vector maxVelocity;
    private final Vector accelaration;
    private boolean isFacingRight;
    private Arena arena;


    public Player(int x, int y, Arena arena) {
        super(x, y);
        this.velocity = new Vector(0,0);
        this.maxVelocity = new Vector(3,3);
        this.accelaration = new Vector(0.5,3);
        this.isFacingRight = true;
        this.currentState = new GroundState(this);
    }

    public Player(int x, int y, int width, int height, Arena arena) throws IOException {
        super(x, y, width, height);
        this.velocity = new Vector(0,0);
        this.maxVelocity = new Vector(3,3);
        this.accelaration = new Vector(0.5,3);
        this.arena = arena;
        this.currentState = new GroundState(this);
    }

    public Arena getArena() {
        return arena;
    }

    public void decreaseLives() {
        this.lives--;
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


    /*public void startRunning(boolean movingRight) {
        if (currentState instanceof RunningState runningState) {
            // Atualiza a direção e mantém a aceleração
            runningState.setKeyPressed(true);
            runningState.setDirection(movingRight);
        } else {
            // Define um novo estado de corrida com aceleração e atrito mais suaves
            this.setState(new RunningState(movingRight, 1.0, 3.0, 0.3, 0.2));
        }
    }


    public void stopRunning() {
        // Se o jogador está em RunningState, ativa o atrito
        if (currentState instanceof RunningState) {
            ((RunningState) currentState).setKeyPressed(false);
        }
    }*/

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




}
