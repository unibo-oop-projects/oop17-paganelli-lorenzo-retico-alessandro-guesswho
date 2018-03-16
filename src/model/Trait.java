package model;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import utilities.ToString;
import static model.Feature.*;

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
    HAT(), 
    /***/
    GLASSES(), 
    /***/
    GENDER(Gender.class);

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
