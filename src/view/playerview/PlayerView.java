package view.playerview;

import java.util.Set;

import controller.Controller;
import model.character.Character;
import model.question.Question;

/**
 * 
 * Player GUI.
 *
 */
public interface PlayerView {

    /**
     * Enable/disable the GUI buttons.
     * @param b the boolean (true to enable, false to disable)
     */
    void setEnabled(boolean b);

    /**
     * Update the set of possible characters.
     * @param remaining the possible characters
     */
    void updateCharacters(Set<Character> remaining);

    /**
     * Update the set of question about opponent's character.
     * @param remaining the possible questions
     */
    void updateQuestions(Set<Question> remaining);

    /**
     * Update the remaining attempts' label.
     */
    void decreaseAttempts();

    /**
     * Show a question.
     * @param question the opponent's question.
     * @return the answer
     * @throws InterruptedException in case of interruption (for instance: opponent's quit).
     */
    boolean showQuestion(String question) throws InterruptedException;

    /**
     * Show a message.
     * @param message the message to show
     * @throws InterruptedException in case of interruption (for instance: opponent's quit).
     */
    void showMessage(String message) throws InterruptedException;

    /**
     * Show an error message.
     * @param message the message.
     */
    void showErrorMessage(String message);

    /**
     * Close the view.
     * @param message the message to show before closing.
     * @param controller the controller to which communicate the closing.
     */
    void close(String message, Controller controller);

}
