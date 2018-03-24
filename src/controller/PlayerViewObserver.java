package controller;

import model.player.Player;
import model.question.Question;

/**
 * Modeling interface for game's Controller.
 */
public interface PlayerViewObserver {

    /**
     * Ask the opponent to answer to the question.
     * @param question the question
     * @throws IllegalArgumentException in case of null argument
     */
    void askOpponent(Question question);

    /**
     * Allows to try to guess by giving a Character's name.
     * @param name the name
     */
    void guessCharacter(String name);

    /**
     * Players communicate that they had selected their characters.
     * @param characterName the name of the character selected
     * @param player the player that has selected the character
     * @throws IllegalArgumentException in case of null argument
     * @throws IllegalStateException in case all Human Players has yet selected its player
     */
    void select(Player player, String characterName);

}
