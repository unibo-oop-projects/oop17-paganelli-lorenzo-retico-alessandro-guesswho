package model.question;

import model.attribute.*;
import model.attribute.feature.Trait;

/**
 * Factory for Questions.
 */
public final class QuestionFactory {

    private QuestionFactory() {
    }

    /**
     * Allows to get a Question given an Attribute.
     * @throws IllegalArgumentException
     *                  in case of null argument
     * @param attribute the Attribute
     * @return the Question
     */
    public static Question from(final Attribute attribute) {
        return new QuestionImpl(attribute);
    }

    /**
     * Allows to get a Question given a Trait and a Set of Object representing its features.
     * @param <T> the most common super type of the features
     * @throws IllegalArgumentException
     *                  in case of null argument
     *                  or in case the Trait does not support the specified Features
     * @param trait the Trait
     * @param features the Features
     * @return the Question
     */
    @SafeVarargs
    public static <T> Question from(final Trait trait, final T...features) {
        return new QuestionImpl(AttributeFactory.from(trait, features));
    }

}
