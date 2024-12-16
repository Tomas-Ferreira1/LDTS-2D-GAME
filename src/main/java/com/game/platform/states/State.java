package com.game.platform.states;

import com.game.platform.Application;
import com.game.platform.GUI.GUI;
import com.game.platform.controller.Controller;
import com.game.platform.view.View;

import java.io.IOException;

public abstract class State<T> {
     private T model;
     private Controller<T> controller;
     private View<T> view;

    public State (T model) throws IOException {
        this.model = model;
        this.view = getView();
        this.controller = getController();
    }

    protected abstract View<T> getView() throws IOException;

    protected abstract Controller<T> getController();

    public T getModel() {
        return model;
    }

    public void step(Application application, GUI gui, long time) throws IOException {
        GUI.Action action = gui.getAction();
        controller.step(application, action, time);
        view.draw(gui);
    }
}
