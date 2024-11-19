package com.game.platform.controller;

import com.game.platform.Application;
import com.game.platform.GUI.GUI;

import java.io.IOException;

public abstract class Controller<T>{
    private T model;

    public Controller(T model) {
        this.model = model;
    }

    public T getModel() {
        return model;
    }

    public abstract void step(Application application, GUI.Action action, long time) throws IOException;
}
