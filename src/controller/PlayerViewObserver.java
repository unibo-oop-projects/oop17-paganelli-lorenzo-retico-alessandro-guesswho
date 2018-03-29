package controller;

import model.question.Question;

/***/
public interface PlayerViewObserver {

    /**
     * Ask the opponent to answer to the question.
     * @param question the question
     * @throws IllegalArgumentException in case of null argument
     */
    void askOpponent(Question question);

    /**
     * Allows to try to guess by giving a Character's name.
     * @param name the name
     */
    void guessOpponentCharacter(String name);

    /**
     * @param name .
     */
    void select(String name);

    /**
     * 
     */
    void quit();

}
