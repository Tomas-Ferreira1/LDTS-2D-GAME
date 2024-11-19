package com.game.platform.view.game;

import com.game.platform.GUI.GUI;
import com.game.platform.model.elements.Element;
import com.game.platform.model.elements.fixed.Coin;

public class CoinView implements ElementView<Coin> {
    @Override
    public void draw(Coin coin, GUI gui) {gui.drawCoin(coin.getPosition());}
}
