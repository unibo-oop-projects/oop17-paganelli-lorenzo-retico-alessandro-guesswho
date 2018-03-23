package controller;

import model.player.Player;
import model.question.Question;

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
    void askOpponent(Question question);
    /**
     * Try to guess opponent's character.
     * @param character the character the player thinks is the opponent's character
     * @throws IllegalArgumentException in case of null argument
     */
    void tryToGuess(String character);
    /**
     * Players communicate that they had selected their characters.
     * @param character the character selected
     * @param player the player that has selected the character
     * @throws IllegalArgumentException in case of null argument
     * @throws IllegalStateException in case all Human Players has yet selected its player
     */
    void hasSelected(String character, Player player);

}
