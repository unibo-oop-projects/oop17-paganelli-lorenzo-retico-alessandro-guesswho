package model.attribute;

/**
 * Collects all the supported features.
 */
public interface Feature {

    /***/
    enum HairStyle {
        CURLY, STRAIGHT;
    }
    /***/
    enum Length {
        SHORT, LONG;
    }
    /***/
    enum Color {
        BLACK, WHITE, BROWN, BLONDE, GREEN, ORANGE;
    }
    /***/
    enum Gender {
        MALE, FEMALE;
    }
    /***/
    enum EyesColor {
        BROWN, BLUE;
    }
    /***/
    enum Dimension {
        BIG, SMALL;
    }

}
