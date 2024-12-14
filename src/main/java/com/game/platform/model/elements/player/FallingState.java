package com.game.platform.model.elements.player;

import com.game.platform.model.Arena.Arena;
import com.game.platform.model.elements.CollisionBox;
import com.game.platform.model.elements.Position;
import com.game.platform.model.elements.Vector;

public class FallingState extends PlayerState {

    private static final double GRAVITY = 0.1;  // Gravidade que afeta a queda

    public FallingState(Player player) {
        super(player);
    }

    @Override
    public Vector updateVelocity(Vector velocity) {
        Vector newVelocity = new Vector(
                velocity.x() * getPlayer().getArena().getFriction(),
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
        if (getPlayer().isOnGround())
            return getNextGroundState();
        return this;
    }

    /*@Override
    public void handle(Player player, Arena arena) {
        // Atualiza a posição Y do jogador com a gravidade
        Position currentPos = player.getPosition();
        Position newPos = currentPos.goDown();  // Move para baixo no eixo Y

        // Cria a colisão na nova posição do jogador
        CollisionBox newCollisionBox = new CollisionBox(newPos, player.getCollisionBox().getWidth(), player.getCollisionBox().getHeight());

        // Verifica se a nova posição está livre (sem colisão com obstáculos, como o chão ou paredes)
        if (arena.isEmpty(newCollisionBox)) {
            // Se a posição estiver livre, o jogador pode continuar caindo
            player.setPosition(newPos);
        } else {
            // Se houver uma colisão (por exemplo, o jogador atingiu o chão ou uma plataforma), o jogador para de cair
            player.setState(new GroundState());
            player.getPosition().setY(currentPos.getY());  // Posiciona o jogador no "chão"
        }
    }*/
}
