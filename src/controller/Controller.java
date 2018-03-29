package controller;

import controller.playercontroller.PlayerController;
import model.question.Question;

/***/
public interface Controller {

    /**
     * @param player .
     * @param characterName .
     */
    void selected(PlayerController player, String characterName);

    /**
     * @param question .
     */
    void askOpponent(Question question);

    /**
     * @param name .
     */
    void guessOpponentCharacter(String name);

    /**
     * @param player .
     */
    void quitGame(PlayerController player);

}
