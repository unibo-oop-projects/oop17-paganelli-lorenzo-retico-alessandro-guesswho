package concurrentcontroller.playercontroller;

import java.lang.reflect.InvocationTargetException;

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
        WON, LOST, PLAYING, OPPONENT_EXIT;
    }

    /**
     * @return .
     */
    Player getPlayer();

    /**
     * @throws InterruptedException 
     * @throws InvocationTargetException 
     */
    void play() throws InvocationTargetException, InterruptedException;

    /**
     * @param question .
     * @return .
     * @throws InterruptedException 
     * @throws InvocationTargetException 
     */
    boolean ask(Question question) throws InvocationTargetException, InterruptedException;

    /**
     * @param name .
     * @return .
     * @throws InterruptedException 
     * @throws InvocationTargetException 
     */
    boolean guess(String name) throws InvocationTargetException, InterruptedException;

    /**
     * @param question .
     * @param answer .
     * @throws InterruptedException 
     * @throws InvocationTargetException 
     */
    void registerAnswer(Question question, boolean answer) throws InvocationTargetException, InterruptedException;

    /**
     * @param name .
     * @param answer .
     * @throws InterruptedException 
     * @throws InvocationTargetException 
     */
    void registerAnswer(String name, boolean answer) throws InvocationTargetException, InterruptedException;

    /**
     * @return .
     */
    Status checkStatus();

    /**
     * @param status .
     * @throws InterruptedException 
     * @throws InvocationTargetException 
     */
    void endGame(Status status) throws InvocationTargetException, InterruptedException;

}
