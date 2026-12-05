package com.cennetmod.core.anim;

public enum AnimPriority {
    IDLE(0),
    LOCOMOTION(10),
    ROLL(20),
    ATTACK(30),
    FIRST_INTRO_LOCKED(100);

    public final int weight;
    AnimPriority(int weight) {
        this.weight = weight;
    }
}
