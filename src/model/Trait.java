package model;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import utilities.ToString;

/**
 * Enum representing possible Traits.
 * Each one has a Set of possible Features, it can not be created an Attribute describing a Trait 
 * with Features not belonging to the Set of its possible ones.
 */
public enum Trait {

    /***/
    HAIRS(Feature.Color.class, Feature.Length.class, Feature.HairStyle.class), 
    /***/
    @ToString(article = "a")
    BEARD(Feature.Color.class), 
    /***/
    MOUSTACHE(), 
    /***/
    @ToString(article = "a")
    HAT(), 
    /***/
    GLASSES(), 
    /***/
    GENDER(Feature.Gender.class);

    private final Set<Class<?>> features;

    Trait(final Class<?>... features) {
        this.features = new HashSet<>(Arrays.asList(features));
    }

    /**
     * @return the Set of possible Features
     */
    public Set<Class<?>> getPossibleFeatures() {
        return Collections.unmodifiableSet(features);
    }

    /**
     * @return a String representation of this Trait
     */
    public String toString() {
        final Field f = Trait.class.getFields()[ordinal()];
        return (f.isAnnotationPresent(ToString.class) ? f.getAnnotation(ToString.class).article() + " "
                : "") + name().toLowerCase(Locale.ITALIAN);

    }

    /**
     * This class collects different Feature's enumerations.
     */
    public static final class Feature {

        private Feature() {
        }

        /***/
        public enum HairStyle {
            /***/
            CURLY, STRAIGHT;
        }
        /***/
        public enum Length {
            /***/
            SHORT, LONG;
        }
        /***/
        public enum Color {
            /***/
            BLACK, WHITE, BROWN, BLONDE, GREEN;
        }
        /***/
        public enum Gender {
            /***/
            MALE, FEMALE;
        }

    }

}
