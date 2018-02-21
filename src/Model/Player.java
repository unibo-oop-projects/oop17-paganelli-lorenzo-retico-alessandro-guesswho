package Model;

import java.util.*;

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
     * @return the remaining number of attempts to guess opponent's Character
     */
    int getRemainingAttempts();
    
    /**
     * Allows to select a Character by giving his/her name.
     * @param name, the Character's name
     */
    void select(String name);
    
    /**
     * Allows to get the possible questions from the Set of remaining Characters.
     * @return a Set of String, each one a possible question
     */
    Set<String> availableQuestions();
    
    /**
     * Allows to decrease the number of remaining attempts.
     */
    void decreaseAttempts();
    
    /**
     * Allows to filter the possible remaining Characters through an Attribute the should have or not.
     * @param attribute
     * @param b, a boolean that indicates if the Characters should have or not the attribute
     */
    void filter(Attribute attribute, boolean b);

    /**
     * Allows to remove a particular Character by giving his/her name.
     * @param name
     */
    void remove(String name);
    
}
