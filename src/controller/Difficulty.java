package controller;

import model.Ai.CpuAbility;

/**
 * 
 * An enumeration representing possible game's stage.
 *
 */
public enum Difficulty {
     /**
      * Normal stage.
      */
    NORMAL(CpuAbility.BEGINNER, 3),
    /**
     * Master stage.
     */
    HARD(CpuAbility.ADVANCED, 1);

    private final CpuAbility cpuAbility;
    private final int attempts;

    Difficulty(final CpuAbility cpuAbility, final int attempts) {
        this.cpuAbility = cpuAbility;
        this.attempts = attempts;
    }

    CpuAbility getCpuAbility() {
        return cpuAbility;
    }

    int getAttempts() {
        return attempts;
    }
}
