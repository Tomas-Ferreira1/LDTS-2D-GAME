package com.game.platform.states;

import com.game.platform.controller.Controller;
import com.game.platform.controller.game.ArenaController;
import com.game.platform.model.Arena.Arena;
import com.game.platform.view.View;
import com.game.platform.view.game.GameView;

import java.io.IOException;

public class GameState extends State<Arena> {
    public GameState(Arena arena) throws IOException {
        super(arena);
    }

    @Override
    protected View<Arena> getView() {
        return new GameView(getModel());
    }

    @Override
    protected Controller<Arena> getController() {
        return new ArenaController(getModel());
    }

}
