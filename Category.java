package com.fever.visual.module;

public enum Category {
    VISUAL("Visual"),
    HUD("HUD"),
    RENDER("Render");

    private final String name;

    Category(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
