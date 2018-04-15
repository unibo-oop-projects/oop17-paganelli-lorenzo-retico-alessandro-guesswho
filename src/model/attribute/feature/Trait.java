package model.attribute.feature;

import static model.attribute.feature.PhysicalFeature.*;
import java.util.*;
import utilities.ToString;

/**
 * Enumeration representing supported Traits, each one has a Set of Domains representing the possible features Domains.
 * For instance: "hairs" trait has a Set of Domains composed by hairstyle, color, length..
 */
public enum Trait {

    /*
     * Note that a Trait stores a Set of Domain instances, because it is not possible to get an Enumeration
     * instance outside of its values EnumDomains are stored by giving a random value of the Enumeration.
     */
    /***/
    NAME(StringDomain.getInstance()), 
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
