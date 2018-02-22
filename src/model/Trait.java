package model;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/**
 * 
 */
public enum Trait {

    /**
     */
    HAIRS(Feature.Color.class, Feature.Length.class, Feature.HairStyle.class), 
    /**
     */
    BEARD("a", Feature.Color.class), 
    /**
     */
    MOUSTACHE(), 
    /**
     */
    HAT("a"), 
    /**
     */
    GLASSES(), 
    /**
     */
    GENDER(Feature.Gender.class);

    private final Set<Class<?>> features;
    private String article = "";

    Trait(final Class<?>... features) {
        this.features = new HashSet<>(Arrays.asList(features));
    }

    Trait(final String article, final Class<?>... features) {
        this(features);
        this.article = article;
    }

    /**
     * @return the possible features
     */
    public Set<Class<?>> getPossibleFeatures() {
        return Collections.unmodifiableSet(features);
    }

    /**
     * @return the article if present, an empty String otherwise
     */
    public String article() {
        return this.article;
    }

    /**
     * @return .
     */
    public String toString() {
        return super.toString().toLowerCase(Locale.ITALIAN);
    }

    /**
     * 
     */
    public static class Feature {

        /**
         * 
         */
        public enum HairStyle {
            /**
             */
            CURLY, 
            /**
             */
            STRAIGHT;
        }
        /**
         * 
         */
        public enum Length {
            /**
             */
            SHORT, 
            /**
             */
            LONG;
        }
        /**
         * 
         */
        public enum Color {
            /**
             */
            BLACK, 
            /**
             */
            WHITE, 
            /**
             */
            BROWN, 
            /**
             */
            BLONDE, 
            /**
             */
            GREEN;
        }
        /**
         * 
         */
        public enum Gender {
            /**
             */
            MALE, 
            /**
             */
            FEMALE;
        }

    }

}
