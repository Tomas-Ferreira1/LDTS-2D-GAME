package com.game.platform.view.game;

import com.game.platform.GUI.GUI;
import com.game.platform.model.elements.player.Player;
import com.game.platform.view.sprites.Sprite;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class PlayerView implements ElementView<Player> {
    private Sprite idleSprite;
    private Sprite walkingSprite;
    private Sprite runningSprite;
    private Sprite jumpingSprite;
    private Sprite fallingSprite;

    public PlayerView() throws IOException {
        // Carregar sprites para animação de idle, andar, correr, pular e cair
        this.idleSprite = new Sprite(Arrays.asList(
                "src/main/resources/Sprites/Player/player.png"
        ));
        this.runningSprite = new Sprite(Arrays.asList(
                "src/main/resources/Sprites/Player/player.png",
                "src/main/resources/Sprites/Player/right-run.png"
        ));
        this.jumpingSprite = new Sprite(Arrays.asList(
                "src/main/resources/Sprites/Player/player-jump.png"
        ));
        this.fallingSprite = new Sprite(Arrays.asList(
                "src/main/resources/Sprites/Player/player-jump.png"
        ));

    }

    @Override
    public void draw(Player player, GUI gui) {
        // Selecionar o sprite correto baseado na animação
        Sprite currentSprite;
        long frameCount = System.currentTimeMillis(); // Contagem de quadros usando o tempo
        switch (player.getAnimation()) {
            case "jumping":
                currentSprite = jumpingSprite;
                break;
            case "falling":
                currentSprite = fallingSprite;
                break;
            case "running":
                currentSprite = runningSprite;
                break;
            case "walking":
                currentSprite = walkingSprite;
                break;
            default:
                currentSprite = idleSprite;
                break;
        }

        // Desenha o sprite na tela, iterando os quadros
        currentSprite.draw(gui.getTextGraphics(), player.getPosition().getX(), player.getPosition().getY(), frameCount);
    }
}