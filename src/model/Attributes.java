package model;

import java.util.stream.Collectors;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import utilities.Messages;

/**
 * Utility class for Attributes.
 * Note that there is no way to include Features that do not belong to the Trait you are describing,
 * in that case an IllegalArgumentException will be thrown.
 */
public final class Attributes {

    private Attributes() {
    }

    /**
     * Allows to build an Attribute, given a Trait and a Set of feature.
     * @param trait 
     *              the trait the Attribute will represent
     * @param features
     *              the features of the Attribute
     * @return the Attribute 
     */
    public static Attribute build(final Trait trait, final Set<Enum<?>> features) {
        return new AttributeImpl(trait, features);
    }

    /**
     * Allows to build an Attribute, given a Trait and a variable number of features.
     * @param trait 
     *              the trait the Attribute will represent
     * @param features
     *              the features of the Attribute
     * @return the Attribute 
     */
    public static Attribute build(final Trait trait, final Enum<?>... features) {
        return Attributes.build(trait, new HashSet<>(Arrays.asList(features)));
    }

    /**
     * Allows to get an Attribute from a question.
     * @param question
     *              the question
     * @return the Attribute the question represents
     */
    public static Attribute fromQuestion(final String question) {
        return Attributes.valueOf(question.replace(Messages.QUESTION_SUFFIX, "")
                .replace(Messages.QUESTION_PREFIX, "")
                .replace(Messages.GENDER_QUESTION_PREFIX, ""));
    }

    /**
     * Allows to get an Attribute from a String, words order does not matter.
     * @throws IllegalArgumentException 
     *              in case the String does not match with any Attribute
     * @param string
     *              the String representing the Attribute
     * @return the Attribute
     */
    public static Attribute valueOf(final String string) {
        switch (string) {
            case "male" : return Attributes.build(Trait.GENDER, Feature.Gender.MALE);
            case "female" : return Attributes.build(Trait.GENDER, Feature.Gender.FEMALE);
            default : 
                final Trait trait = Attributes.getTrait(string); 
                return Attributes.build(trait, Attributes.getFeatures(string, trait));
        }
    }

    /*
     * Allows to get the Trait from a String representing an Attribute.
     */
    private static Trait getTrait(final String attribute) {
        return Arrays.stream(Trait.values()).filter(trait -> attribute.contains(trait.toString()))
            .findFirst().orElseThrow(() -> new IllegalArgumentException("String does not contain a Trait: " + attribute));
    }

    /*
     * Allows to get the Features from a String representing an Attribute, given the Trait it describes.
     */
    private static Set<Enum<?>> getFeatures(final String features, final Trait trait) {
        return trait.getPossibleFeatures().stream()
            .flatMap(possibleFeature -> Arrays.stream((Enum<?>[]) possibleFeature.getEnumConstants()))
            .filter(feature -> features.contains(feature.toString().toLowerCase(Locale.ITALIAN)))
            .collect(Collectors.toSet());
    }

}
