package Model;

import java.util.*;

/** 
 * Modeling interface for an Attribute, composed by a Trait and a Set of Feature.
 */
public interface Attribute {
    
    /**
     * Getter method.
     * @return the Trait this attribute describes 
     *          for instance: HAIRS, BEARD..
     */
    Trait getTrait();
    
    /**
     * Getter method.
     * @return an unmodifiable Set of Enum<?> representing the Attribute's Set of features
     *          for instance: Feature.Color.BLACK, Feature.HairStyle.CURLY..
     */
    Set<Enum<?>> getFeatures();
    
    /**
     * @return a Set of String representing the possible questions about this Attribute.
     *          One for each feature.
     */
    Set<String> toQuestions();
    
    /**
     * Checks if the attribute is a sub-attribute of another one, i.e. it is more specific.
     *          for instance: black, curly hairs is a sub-attribute of black hairs.
     */
    boolean isSubAttributeOf(Attribute other);
}
