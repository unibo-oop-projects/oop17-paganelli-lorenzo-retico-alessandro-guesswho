package controller;

import model.question.Question;

/**
 * 
 * Allows to have PlayerController and PlayerView interact whit each other. 
 *
 */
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
     * Allows to select player's character.
     * @param name the character's name.
     */
    void select(String name);

    /**
     * Allows to quit the game before it's finish.
     */
    void quit();

}
