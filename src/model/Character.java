package Model;

import java.util.*;

/**
 * Modeling interface for a Character, composed by a Name and a Set of Attribute.
 */
public interface Character {
    
    /**
     * Getter method.
     * @return a String representing Character's name
     */
    String getName();
    
    /**
     * Getter method.
     * @return an unmodifiable Set of Attributes representing Character's attributes 
     */
    Set<Attribute> getAttributes();
    
    /**
     * Checks if the Character has a particular Attribute.
     * @param attribute
     *          the Attribute to seek for
     * @return true if the Character has the attribute, false otherwise
     */
    boolean has(Attribute attribute);

}
