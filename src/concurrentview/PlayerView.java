package concurrentview;
/**
 * 
 * Modeling interface for game's view.
 *
 */
public interface PlayerView {
    /**
     * Update the GUI.
     */
    void update();
    /**
     * Allows to change remaining buttons state.
     * @param bool true to enable, false to disable
     */
    void setEnabled(boolean bool);
    /**
     * Show the question that the opponent ask for.
     * @param question the opponent's question
     * @return the answer
     */
    boolean showQuestion(String question);
    /**
     * Show a message.
     * @param message the message
     */
    void showMessage(String message);
    /**
     * Show endGame message and close the view.
     * @param message the message
     */
    void gameFinished(String message);
}
