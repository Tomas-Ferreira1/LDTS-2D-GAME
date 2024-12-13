package com.game.platform.model.elements.player;

import com.game.platform.model.Arena.Arena;
import com.game.platform.model.elements.CollisionBox;
import com.game.platform.model.elements.Position;

public class RunningState extends PlayerState {

    private double velocityX; // Velocidade atual no eixo X
    private final double maxVelocityX; // Velocidade máxima no eixo X
    private final double accelerationX; // Aceleração horizontal
    private final double friction; // Atrito ao parar
    private final double initialVelocityX; // Velocidade inicial mínima
    private boolean movingRight; // Indica a direção atual do movimento
    private boolean keyPressed; // Indica se a tecla está pressionada

    public RunningState(boolean movingRight, double initialVelocityX, double maxVelocityX, double accelerationX, double friction) {
        this.movingRight = movingRight;
        this.initialVelocityX = initialVelocityX; // Velocidade mínima ao iniciar o movimento
        this.velocityX = 0; // Começa parado
        this.maxVelocityX = maxVelocityX;
        this.accelerationX = accelerationX;
        this.friction = friction;
        this.keyPressed = true; // Inicialmente, a tecla está pressionada
    }

    public void setKeyPressed(boolean keyPressed) {
        this.keyPressed = keyPressed;
    }

    public void setDirection(boolean movingRight) {
        this.movingRight = movingRight;
    }

    @Override
    public void handle(Player player, Arena arena) {
        if (keyPressed) {
            // Aplica velocidade inicial mínima se estiver parado
            if (velocityX == 0) {
                velocityX = initialVelocityX;
            }

            // Aceleração enquanto a tecla está pressionada
            if (velocityX < maxVelocityX) {
                velocityX += accelerationX;
            }
        } else {
            // Atrito ao parar
            velocityX -= friction;
            if (velocityX < 0) velocityX = 0; // Evita valores negativos
        }

        // Calcula a nova posição no eixo X
        Position currentPos = player.getPosition();
        int horizontalDelta = movingRight ? (int) velocityX : (int) -velocityX;
        Position horizontalPos = currentPos.goRight(horizontalDelta);

        // Aplicar gravidade enquanto o jogador está no ar
        double velocityY = player.getVelocityY(); // Obter a velocidade vertical atual do jogador
        Position verticalPos = new Position(horizontalPos.getX(), (int) (horizontalPos.getY() + velocityY));

        // Verificar colisão para o movimento combinado
        CollisionBox combinedCollisionBox = new CollisionBox(verticalPos, player.getCollisionBox().getWidth(), player.getCollisionBox().getHeight());

        if (arena.isEmpty(combinedCollisionBox)) {
            // Se não houver colisões, atualiza a posição do jogador
            player.setPosition(verticalPos);
            player.setVelocityY(velocityY + Player.GRAVITY); // Atualiza a velocidade vertical com a gravidade
            if (player.getVelocityY() > Player.MAX_FALL_SPEED) {
                player.setVelocityY(Player.MAX_FALL_SPEED); // Limitar a velocidade de queda
            }
        } else {
            // Se houver colisão, ajusta o jogador para o estado de chão
            player.setState(new GroundState());
            player.getPosition().setY(verticalPos.getY() - 1); // Ajusta o jogador para ficar acima da colisão
            player.setVelocityY(0); // Reseta a velocidade vertical
        }
    }
}
