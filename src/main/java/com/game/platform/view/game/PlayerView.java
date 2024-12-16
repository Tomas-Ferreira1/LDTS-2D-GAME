package com.game.platform.view.game;

import com.game.platform.GUI.GUI;
import com.game.platform.model.elements.player.Player;
import com.game.platform.view.sprites.Sprite;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class PlayerView implements ElementView<Player> {
    private Sprite idleSpriteRight;
    private Sprite idleStaticSpriteRight;
    private Sprite walkingSpriteRight;
    private Sprite runningSpriteRight;
    private Sprite jumpingSpriteRight;
    private Sprite fallingSpriteRight;
    private Sprite idleSpriteLeft;
    private Sprite idleStaticSpriteLeft;
    private Sprite walkingSpriteLeft;
    private Sprite runningSpriteLeft;
    private Sprite jumpingSpriteLeft;
    private Sprite fallingSpriteLeft;

    public PlayerView() throws IOException {
        this.idleSpriteLeft = new Sprite(Arrays.asList(
                "src/main/resources/Sprites/Player/player-left.png"
        ));
        this.idleStaticSpriteLeft = new Sprite(Arrays.asList(
                "src/main/resources/Sprites/Player/player-static-left.png"
        ));

        this.walkingSpriteLeft = new Sprite(Arrays.asList(
                "src/main/resources/Sprites/Player/player-left.png"
        ));
        this.runningSpriteLeft = new Sprite(Arrays.asList(
                "src/main/resources/Sprites/Player/left-run.png"
        ));
        this.jumpingSpriteLeft = new Sprite(Arrays.asList(
                "src/main/resources/Sprites/Player/player-jump-left.png"
        ));
        this.fallingSpriteLeft = new Sprite(Arrays.asList(
                "src/main/resources/Sprites/Player/player-jump-right.png"
        ));
        this.idleSpriteRight = new Sprite(Arrays.asList(
                "src/main/resources/Sprites/Player/player-right.png"
        ));
        this.idleStaticSpriteRight = new Sprite(Arrays.asList(
                "src/main/resources/Sprites/Player/player-static-right.png"
        ));
        this.runningSpriteRight = new Sprite(Arrays.asList(
                "src/main/resources/Sprites/Player/right-run.png"
        ));
        this.walkingSpriteRight = new Sprite(Arrays.asList(
                "src/main/resources/Sprites/Player/player-right.png"
        ));
        this.jumpingSpriteRight = new Sprite(Arrays.asList(
                "src/main/resources/Sprites/Player/player-jump-right.png"
        ));
        this.fallingSpriteRight = new Sprite(Arrays.asList(
                "src/main/resources/Sprites/Player/player-jump-right.png"
        ));

    }

    @Override
    public void draw(Player player, GUI gui) {
        // Selecionar o sprite correto baseado na animação
        Sprite currentSprite;
        long frameCount = System.currentTimeMillis(); // Contagem de quadros usando o tempo
        if (player.isFacingRight()) {
            currentSprite = switch (player.getAnimation()) {
                case "jumping" -> jumpingSpriteRight;
                case "falling" -> fallingSpriteRight;
                case "running" -> runningSpriteRight;
                case "walking" -> walkingSpriteRight;
                default -> (frameCount / 500 % 2 == 0) ? idleSpriteRight : idleStaticSpriteRight;
            };
            currentSprite.draw(gui.getTextGraphics(), player.getPosition().getX(), player.getPosition().getY(), frameCount);
        } else {
            currentSprite = switch (player.getAnimation()) {
                case "jumping" -> jumpingSpriteLeft;
                case "falling" -> fallingSpriteLeft;
                case "running" -> runningSpriteLeft;
                case "walking" -> walkingSpriteLeft;
                default -> (frameCount / 500 % 2 == 0) ? idleSpriteLeft : idleStaticSpriteLeft;
            };
            currentSprite.draw(gui.getTextGraphics(), player.getPosition().getX(), player.getPosition().getY(), frameCount);
        }
    }
}