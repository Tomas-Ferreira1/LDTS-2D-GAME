package com.game.platform.controller;

public class Controller<T>{
    private T model;

    public Controller(T model) {
        this.model = model;
    }

    public T getModel() {
        return model;
    }
}
