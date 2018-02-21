package controller;

import model.Ai.Difficulty;

/**
 * 
 * An enumeration representing possible game's stage.
 *
 */
public enum Stage {
     /**
      * Normal stage.
      */
    NORMAL(Difficulty.EASY, 3),
    /**
     * Master stage.
     */
    MASTER(Difficulty.HARD, 1);

    private final Difficulty difficulty;
    private final int attempts;

    Stage(final Difficulty difficulty, final int attempts) {
        this.difficulty = difficulty;
        this.attempts = attempts;
    }

    Difficulty getDifficulty() {
        return difficulty;
    }

    int getAttempts() {
        return attempts;
    }
}
