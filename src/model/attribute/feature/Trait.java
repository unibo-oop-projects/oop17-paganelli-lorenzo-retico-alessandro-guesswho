package model.attribute.feature;

import static model.attribute.feature.PhysicalFeature.*;
import java.util.*;
import utilities.ToString;

/**
 * Enumeration representing supported Traits, each one has a Set of possible Features.
 */
public enum Trait {

    /***/
    NAME(StringDomain.getInstance()), //s -> s), 
    /***/
    HAIRS(Color.BLACK, HairStyle.CURLY, Length.SHORT),
    /***/
    @ToString(article = "a")
    BEARD(Color.BLACK),
    /***/
    MOUSTACHE(Color.BLACK), 
    /***/
    @ToString(article = "a")
    HAT, 
    /***/
    GLASSES, 
    /***/
    GENDER(Gender.MALE),
    /***/
    @ToString(article = "a")
    NOSE(Dimension.SMALL),
    /***/
    EYES(EyeColor.BROWN),
    /***/
    @ToString(article = "a")
    MOUTH(Dimension.SMALL),
    /***/
    COMPLEXION(Complexion.LIGHT),
    /***/
    @ToString(article = "a")
    MASK,
    /***/
    EARRING;

    private final Set<Domain<?>> features;

    @SafeVarargs
    Trait(final Domain<?>... features) {
        this.features = new HashSet<>(Arrays.asList(features));
    }

    /**
     * @return the Set of possible Features
     */
    public Set<Domain<?>> getDomains() {
        return Collections.unmodifiableSet(features);
    }

    /**
     * @return a String representation of this Trait
     */
    public String toString() {
        return name().toLowerCase(Locale.ITALIAN);
    }

}
