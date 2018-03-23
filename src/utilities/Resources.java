package utilities;

import java.awt.Image;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import model.attribute.Attribute;
import model.attribute.AttributeFactory;
import model.attribute.Feature;
import model.attribute.Trait;
import model.character.Character;
import model.character.CharacterBuilderImpl;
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
        final Attribute rufyHairs = AttributeFactory.from(Trait.HAIRS, Feature.Color.BLACK, Feature.Length.SHORT);
        final Character rufy = new CharacterBuilderImpl().setName("rufy")
                .addAll(rufyHairs, AttributeFactory.from(Trait.GENDER, Feature.Gender.MALE), AttributeFactory.fromString("a hat"))
                .build();
        final Attribute zoroHairs = AttributeFactory.from(Trait.HAIRS, Feature.Color.GREEN, Feature.Length.SHORT);
        final Character zoro = new CharacterBuilderImpl().setName("zoro")
                .addAll(zoroHairs, AttributeFactory.from(Trait.GENDER, Feature.Gender.MALE))
                .build();
        final Attribute robinHairs = AttributeFactory.from(Trait.HAIRS, Feature.Color.BLACK, 
                Feature.Length.LONG, Feature.HairStyle.STRAIGHT);
        final Character robin = new CharacterBuilderImpl().setName("robin")
                .addAll(robinHairs, AttributeFactory.from(Trait.GENDER, Feature.Gender.FEMALE), AttributeFactory.fromString("glasses"))
                .build();
        return new HashSet<>(Arrays.asList(rufy, zoro, robin));
    }

}
