package model.player;

import model.character.Character;
import java.util.Set;

/**
 * Modeling interface for PlayerBuilder.
 * Note that there is no way to build a Player with less than 1 attempt or 2 characters to play with,
 * in that case an IllegalArgumentException will be thrown.
 */
public interface PlayerBuilder {

    /**
     * Allows to set the number of Attempts.
     * @throws IllegalArgumentException
     *                      in case of null argument or
     *                      in case the attempts are less than the minimum to play (i.e. 1)
     * @throws IllegalStateException
     *                      in case it has already been built
     * @param attempts the attempts
     * @return the PlayerBuilder
     */
    PlayerBuilder setAttempts(Integer attempts);

    /**
     * Allows to set the Characters to play with.
     * @throws IllegalArgumentException
     *                      in case of null argument or
     *                      in case the number of Characters is less than the minimum to play (i.e. 2)
     * @throws IllegalStateException
     *                      in case it has already been built
     * @param characters the characters
     * @return the PlayerBuilder
     */
    PlayerBuilder setCharacters(Set<Character> characters);

    /**
     * Allows to build the Player, it can be called just once.
     * @throws IllegalStateException
     *                      in case it has already been built or
     *                      in case the fields have not been set
     * @return the Player
     */
    Player build();

}
