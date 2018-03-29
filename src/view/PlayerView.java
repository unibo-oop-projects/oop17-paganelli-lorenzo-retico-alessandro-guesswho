package view;

import java.util.Set;
import model.character.Character;
import model.question.Question;

/***/
public interface PlayerView {

    /**
     * @param remaining .
     */
    void updateCharacters(Set<Character> remaining);

    /**
     * @param remaining .
     */
    void updateQuestions(Set<Question> remaining);

    /**
     * @param bool .
     */
    void setEnabled(boolean bool);

    /**
     * @param question .
     * @return .
     * @throws InterruptedException .
     */
    boolean showQuestion(String question) throws InterruptedException;

    /**
     * @param message .
     * @param waitForHuman .
     * @throws InterruptedException .
     */
    void showMessage(String message, boolean waitForHuman) throws InterruptedException;

    /**
     * @param message .
     * @param waitForHuman .
     */
    void close(String message, boolean waitForHuman);

}
