package view.playerview;

import java.util.Set;
import model.character.Character;
import model.question.Question;

/***/
public interface PlayerView {

    /**
     * @param b .
     */
    void setEnabled(boolean b);

    /**
     * @param remaining .
     */
    void updateCharacters(Set<Character> remaining);

    /**
     * @param remaining .
     */
    void updateQuestions(Set<Question> remaining);

    /***/
    void decreaseAttempts();

    /**
     * @param question .
     * @return .
     * @throws InterruptedException .
     */
    boolean showQuestion(String question) throws InterruptedException;

    /**
     * @param message .
     * @throws InterruptedException .
     */
    void showMessage(String message) throws InterruptedException;

    /**
     * @param message .
     */
    void showErrorMessage(String message);

    /**
     * @param message .
     */
    void close(String message);

}
