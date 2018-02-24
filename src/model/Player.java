package model;

import java.util.List;
import java.util.Set;

/**
 * Modeling interface for a Player.
 */
public interface Player {

    /**
     * Getter method.
     * @return the Character selected by the Player
     */
    Character getSelected();

    /**
     * Getter method.
     * @return the Set of remaining possible Characters
     */
    Set<Character> getAvailables();

    /**
     * Getter method.
     * @return the number of remaining attempts to guess opponent's Character
     */
    int getRemainingAttempts();

    /**
     * Allows to select a Character by giving his/her name, it can be called just once.
     * @throws IllegalStateException 
     *              in case the Character has already been selected
     *         IllegalArgumentException 
     *              in case of null argument or if the name does not match any Character
     * @param name 
     *              the Character's name
     */
    void select(String name);

    /**
     * Allows to get the possible questions from the Set of remaining Characters.
     * Note that some questions may appear several times
     * @return a List of String, each one a possible question
     */
    List<String> availableQuestions();

    /**
     * Allows to decrease the number of remaining attempts.
     * @throws IllegalStateException 
     *              in case of no remaining attempts
     */
    void decreaseAttempts();

    /**
     * Allows to filter the possible remaining Characters through an Attribute they should have or not.
     * @throws IllegalArgumentException 
     *              in case of null argument
     * @param attribute
     *              the attribute
     * @param b
     *              a boolean that indicates if the Characters should have or not the attribute
     */
    void filter(Attribute attribute, Boolean b);

    /**
     * Allows to remove a particular Character by giving his/her name.
     * @throws IllegalArgumentException 
     *              in case of null argument or if the name does not match with any remaining Character
     * @param name
     *              Character's name
     */
    void remove(String name);

}
