package controller.playercontroller;

import controller.*;
import model.player.Player;
import model.question.Question;

/**
 * Modeling interface for Player Controller.
 * Allows to communicate with Player in the same way, human or cpu.
 */
public interface PlayerController {

    /***/
    enum Status {
        /***/
        WON, LOST, PLAYING;
    }

    /**
     * @return .
     */
    Player getPlayer();

    /**
     * @param controller .
     */
    void play(PlayerViewObserver controller);

    /**
     * @param question .
     * @return .
     */
    boolean ask(Question question);

    /**
     * @param name .
     * @return .
     */
    boolean guess(String name);

    /**
     * @param question .
     * @param answer .
     */
    void registerAnswer(Question question, boolean answer);

    /**
     * @param name .
     * @param answer .
     */
    void registerAnswer(String name, boolean answer);

    /**
     * @return .
     */
    Status checkStatus();

    /**
     * @param status .
     */
    void endGame(Status status);

}
