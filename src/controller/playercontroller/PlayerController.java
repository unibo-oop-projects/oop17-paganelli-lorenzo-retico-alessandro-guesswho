package controller.playercontroller;

import java.util.Optional;

import model.character.Character;
import model.question.Question;

/**
 * 
 * Controller of player.
 *
 */
public interface PlayerController {

    /**
     * Enumeration representing the possible Status of the player.
     */
    enum Status {
        WON, LOST,  PLAYING, OPPONENT_QUIT;
    }

    /**
     * Ask the player who is it's character.
     * @return the character selected by the player.
     */
    Character getSelected();

    /**
     * Allows the player to start its turn.
     */
    void play();

    /**
     * Ask a question to the player.
     * @param question the question to ask
     * @return the answer
     * @throws InterruptedException in case of interruption (for instance: opponent's quit)
     */
    boolean askPlayer(Question question) throws InterruptedException;

    /**
     * Try to guess the player's character.
     * @param name the name of the character.
     * @return the answer.
     * @throws InterruptedException in case of interruption (for instance: opponent's quit).
     */
    boolean guessPlayerCharacter(String name) throws InterruptedException;

    /**
     * Register the answer received by the opponent about it's character's feature.
     * @param question the question the player asked for.
     * @param answer the opponent's answer.
     * @throws InterruptedException in case of interruption (for instance: opponent's quit).
     */
    void registerAnswer(Question question, boolean answer) throws InterruptedException;

    /**
     * Register the answer received by the opponent about it's character's name.
     * @param name the name of opponent's character according the player.
     * @param answer  the opponent's answer.
     * @throws InterruptedException in case of interruption (for instance: opponent's quit).
     */
    void registerAnswer(String name, boolean answer) throws InterruptedException;

    /**
     * Ask the player status.
     * @return the player status.
     */
    Status getStatus();

    /**
     * Communicate to player that game is finished.
     * @param status the player status
     * @param opponentCharacter the opponent's character
     */
    void endGame(Status status, Optional<Character> opponentCharacter);

}
