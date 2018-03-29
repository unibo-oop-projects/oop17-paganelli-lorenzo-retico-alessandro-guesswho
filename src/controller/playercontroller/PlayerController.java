package controller.playercontroller;

import model.question.Question;

/***/
public interface PlayerController {

    /***/
    enum Status {
        /***/
        WON, LOST,  PLAYING, OPPONENT_QUIT;
    }

    /***/
    void play();
    /**
     * @param question .
     * @return .
     * @throws InterruptedException
     *                              in case of interruption (for instance: opponent's quit)
     */
    boolean askPlayer(Question question) throws InterruptedException;

    /**
     * @param name .
     * @return .
     * @throws InterruptedException .
     */
    boolean guessPlayerCharacter(String name) throws InterruptedException;

    /**
     * @param question .
     * @param answer .
     * @throws InterruptedException .
     */
    void registerAnswer(Question question, boolean answer) throws InterruptedException;

    /**
     * @param name .
     * @param answer .
     * @throws InterruptedException .
     */
    void registerAnswer(String name, boolean answer) throws InterruptedException;

    /**
     * @return .
     */
    Status getStatus();

    /**
     * @param status .
     */
    void endGame(Status status);

}
