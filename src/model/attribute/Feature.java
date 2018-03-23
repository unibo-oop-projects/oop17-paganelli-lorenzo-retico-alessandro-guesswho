package model.attribute;

/**
 * Collects all the supported features.
 */
public interface Feature {

    /***/
    enum HairStyle {
        /***/
        CURLY, STRAIGHT;
    }
    /***/
    enum Length {
        /***/
        SHORT, LONG;
    }
    /***/
    enum Color {
        /***/
        BLACK, WHITE, BROWN, BLONDE, GREEN;
    }
    /***/
    enum Gender {
        /***/
        MALE, FEMALE;
    }

}
