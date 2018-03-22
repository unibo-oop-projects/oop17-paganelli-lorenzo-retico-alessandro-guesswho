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
     * @throws IllegalArgumentException in case of null argument
     */
    void askOpponent(String question);
    /**
     * Players communicate that they had selected their characters.
     * @param character the character selected
     * @param player the player that has selected the character
     * @throws IllegalArgumentException in case of null argument
     * @throws IllegalStateException in case all Human Players has yet selected its player
     */
    void select(String character, Player player);

}
