package controller;

import controller.GuessWhoController.Status;
import model.Player;

/***/
public interface PlayerController {

    /**
     * @return .
     */
    Player getPlayer();
    /**
     * @param controller .
     */
    void play(GuessWhoController controller);
    /**
     * @param name .
     */
    void select(String name);
    /**
     * @param question .
     * @return .
     */
    boolean ask(String question);
    /**
     * @param question .
     * @param answer .
     */
    void registerAnswer(String question, boolean answer);
    /**
     * @return .
     */
    boolean hasWon();
    /**
     * @param status .
     */
    void endGame(Status status);
    /**
     * 
     * @return number of remaining attempts
     */
    int getRemainingAttempts();

}
