package utilities;

import java.awt.Image;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import model.Attribute;
import model.Attributes;
import model.Character;
import model.CharacterBuilderImpl;
import model.Trait;
import model.Trait.Feature;
/**
 * 
 * An utility class that allow to load resources.
 *
 */
public final class Resources {

    private Resources() {
    }
    /**
     * Loads images.
     * @return the images set
     */
    public static Set<Image> loadImages() {
        // TODO Auto-generated method stub
        return null;
    }
    /**
     * Loads characters.
     * @return characters'set
     */
    public static Set<Character> loadCharacters() {
        // TODO Auto-generated method stub
        return null;
    }

    /**
     * 
     * @return .
     */
    public static Set<Character> demoPack() {
        final Attribute rufyHairs = Attributes.build(Trait.HAIRS, Feature.Color.BLACK, Feature.Length.SHORT);
        final Character rufy = new CharacterBuilderImpl().setName("rufy")
                .addAll(rufyHairs, Attributes.build(Trait.GENDER, Feature.Gender.MALE), Attributes.valueOf("a hat"))
                .build();
        final Attribute zoroHairs = Attributes.build(Trait.HAIRS, Feature.Color.GREEN, Feature.Length.SHORT);
        final Character zoro = new CharacterBuilderImpl().setName("zoro")
                .addAll(zoroHairs, Attributes.build(Trait.GENDER, Feature.Gender.MALE))
                .build();
        final Attribute robinHairs = Attributes.build(Trait.HAIRS, Feature.Color.BLACK, 
                Feature.Length.LONG, Feature.HairStyle.STRAIGHT);
        final Character robin = new CharacterBuilderImpl().setName("robin")
                .addAll(robinHairs, Attributes.build(Trait.GENDER, Feature.Gender.FEMALE), Attributes.valueOf("glasses"))
                .build();
        return new HashSet<>(Arrays.asList(rufy, zoro, robin));
    }

}
