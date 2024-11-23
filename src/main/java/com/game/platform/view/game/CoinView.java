package com.game.platform.view.game;

import com.game.platform.GUI.GUI;
import com.game.platform.model.elements.fixed.collectable.Coin;
import com.game.platform.view.sprites.Sprite;

import java.io.IOException;

public class CoinView implements ElementView<Coin> {

    private Sprite CoinSprite;

    public CoinView() throws IOException {
        this.CoinSprite = new Sprite("src/main/resources/Sprites/Player/CoinSprite/coin1.png");
    }

    @Override
    public void draw(Coin coin, GUI gui) {CoinSprite.draw(gui.getTextGraphics(), coin.getPosition().getX(), coin.getPosition().getY());}}
