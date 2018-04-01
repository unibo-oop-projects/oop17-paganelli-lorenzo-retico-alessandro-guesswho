package model.attribute;

/**
 * Collects all the supported features.
 */
public interface Feature {

    /***/
    enum HairStyle {
        CURLY, STRAIGHT, BRAIDED;
    }
    /***/
    enum Length {
        SHAVED, SHORT, LONG;
    }
    /***/
    enum Color {
        BLACK, WHITE, BROWN, BLONDE, GREEN, GINGER;
    }
    /***/
    enum Gender {
        MALE, FEMALE;
    }
    /***/
    enum EyeColor {
        BROWN, BLUE;
    }
    /***/
    enum Dimension {
        BIG, SMALL;
    }

}
