package controller;

import controller.playercontroller.PlayerController;
import model.question.Question;

/**
 * 
 * Allows to create players and have them interact whit each other.
 *
 */
public interface Controller {

    /**
     * Players communicate to Controller which character they have selected.
     * @param player the player
     * @param characterName the name of the character selected by the player
     */
    void selected(PlayerController player, String characterName);

    /**
     * Players ask to opponent a question.
     * @param question the question.
     */
    void askOpponent(Question question);

    /**
     * Players try to guess opponent's character.
     * @param name the character's name.
     */
    void guessOpponentCharacter(String name);

    /**
     * Players exit the game before it's finished.
     * @param player the player who has left the game.
     */
    void quitGame(PlayerController player);

    /**
     * Players communicate to controller that they know that game is finished.
     */
    void finishedGame();

}
