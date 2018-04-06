package model.attribute;

import java.util.*;

import static model.attribute.Feature.*;
import utilities.ToString;

/**
 * Enum representing possible Traits, each one has a Set of possible Features.
 * Note that there is no way to include in an Attribute Features that do not belong to the Trait you are describing.
 */
public enum Trait {

    /***/
    HAIRS(Color.class, Length.class, HairStyle.class), 
    /***/
    @ToString(article = "a")
    BEARD(Color.class), 
    /***/
    MOUSTACHE(Color.class), 
    /***/
    @ToString(article = "a")
    HAT, 
    /***/
    GLASSES, 
    /***/
    GENDER(Gender.class),
    /***/
    @ToString(article = "a")
    NOSE(Dimension.class),
    /***/
    EYES(EyeColor.class),
    /***/
    @ToString(article = "a")
    MOUTH(Dimension.class),
    /***/
    SKIN(Complexion.class),
    /***/
    @ToString(article = "a")
    MASK,
    /***/
    EARRING;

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
        return name().toLowerCase(Locale.ITALIAN);
    }

}
