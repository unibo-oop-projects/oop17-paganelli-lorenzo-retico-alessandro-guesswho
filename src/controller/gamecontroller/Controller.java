package controller.gamecontroller;

import controller.playercontroller.PlayerController;
import model.question.Question;

/**
 * Modeling interface for the Controller of the game: manages the creation of View/Player(s) and the progress of the game.
 * This interface defines the way a Player can interact with his opponent.
 */
public interface Controller {

    /**
     * Allows Players to communicate the selected Character.
     * @param player 
     *                  the Controller of the Player
     * @param characterName 
     *                  the name of the selected Character
     */
    void selected(PlayerController player, String characterName);

    /**
     * Allows Players to ask the opponent a Question.
     * @param question 
     *                  the Question to ask.
     */
    void askOpponent(Question question);

    /**
     * Allows Players to guess opponent's character.
     * @param name 
     *                  the Character's name.
     */
    void guessOpponentCharacter(String name);

    /**
     * Allows Players to quit the game (i.e. exit before it's finished).
     * @param player 
     *                  the Controller of the Player who wants to quit.
     */
    void quitGame(PlayerController player);

    /**
     * Allows Players to properly exit the game (i.e. exit after it's finished).
     */
    void finishedGame();

}
