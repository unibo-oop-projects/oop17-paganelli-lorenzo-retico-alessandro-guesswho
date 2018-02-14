package Model;

import java.util.*;
import Model.Trait.Feature.Gender;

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
    
    /**
     * Checks if the Character has a particular Attribute, composed by a trait and some features.
     * @param trait
     *          the Trait of the Attribute
     * @param features
     *          the Features of the Attribute 
     * @return true if the Character has the attribute, false otherwise
     */
    boolean has(Trait trait, Enum<?>... features);
    
    /**
     * Checks if the Character belongs to a particular Gender.
     * @param gender
     * @return true if the Character belongs to specified Gender, false otherwise. 
     */
    boolean is(Gender gender);
    
}
