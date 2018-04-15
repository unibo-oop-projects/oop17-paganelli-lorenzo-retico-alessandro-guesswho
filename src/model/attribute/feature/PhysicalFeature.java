package model.attribute.feature;

/**
 * Collects all the physical features.
 */
public interface PhysicalFeature extends EnumDomain {

    /***/
    enum HairStyle implements EnumDomain {
        STRAIGHT, WAVY, CURLY, BRAIDED;
    }
    /***/
    enum Length implements EnumDomain {
        SHAVED, SHORT, LONG;
    }
    /***/
    enum Color implements EnumDomain {
        BLACK, WHITE, BROWN, BLONDE, GREEN, GINGER, GREY;
    }
    /***/
    enum Gender implements EnumDomain {
        MALE, FEMALE;
    }
    /***/
    enum EyeColor implements EnumDomain {
        BROWN, BLUE;
    }
    /***/
    enum Dimension implements EnumDomain {
        BIG, SMALL;
    }
    /***/
    enum Complexion implements EnumDomain {
        LIGHT, DARK;
    }

}
