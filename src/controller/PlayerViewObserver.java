package controller;

import model.Player;

/**
 * 
 * Modeling interface for game's controller.
 *
 */
public interface PlayerViewObserver {
    /**
     * Ask the opponent to answer to the question.
     * @param question the question
     */
    void askOpponent(String question);
    /**
     * Try to guess opponent's character.
     * @param character the character the player thinks is the opponent's character
     */
    void tryToGuess(String character);
    /**
     * Players communicate that they had selected their characters.
     * @param character the character selected
     * @param player the player that has selected the character
     */
    void hasSelected(String character, Player player);

}
