package view.playerview;

import model.question.Question;

/**
 * Modeling interface for a PlayerView Observer.
 */
public interface PlayerViewObserver {

    /**
     * Allows to ask the opponent a Question.
     * @throws IllegalArgumentException 
     *                  in case of null argument
     * @param question 
     *                  the question
     */
    void askOpponent(Question question);

    /**
     * Allows to guess opponent's Character by giving the believed name.
     * @param name 
     *                  the name
     */
    void guessOpponentCharacter(String name);

    /**
     * Allows to select this Player Character.
     * @param name 
     *                  the selected name.
     */
    void select(String name);

    /**
     * Allows to properly quit the game (i.e. exit before it's finished).
     */
    void quit();

}
