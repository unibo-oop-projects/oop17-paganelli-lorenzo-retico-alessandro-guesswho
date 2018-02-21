package controller;
/**
 * 
 * Modeling interface for game's controller.
 *
 */
public interface GuessWhoViewObserver {
    /**
     * Ask the opponent to answer to the question.
     * @param question the question
     */
    void askOpponent(String question);
    /**
     * Try to guess opponent's character.
     * @param character the character the player thinks is the opponent's character
     */
    void tryGuess(String character);
    /**
     * Players communicate that they had selected their characters.
     */
    void playerSelected();

}
