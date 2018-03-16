package model;

import java.util.Set;

/** 
 * Modeling interface for an Attribute, composed by a Trait and a Set of Feature.
 */
public interface Attribute {

    /**
     * Getter method.
     * @return the Trait this attribute describes 
     *          for instance: Hairs, Beard..
     */
    Trait getTrait();

    /**
     * Getter method.
     * @return an unmodifiable Set of Enum<?> representing the Attribute's Set of features
     *          for instance: Feature.Color.BLACK, Feature.HairStyle.CURLY..
     */
    Set<Enum<?>> getFeatures();

    /**
     * Allows to get the possible questions from this Attribute.
     * @return a Set of String each one a possible question about this Attribute.
     *          One for each feature.
     */
    Set<String> toQuestions();

}
