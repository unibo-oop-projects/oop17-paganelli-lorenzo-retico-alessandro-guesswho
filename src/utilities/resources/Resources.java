package utilities.resources;

import static marvin.MarvinPluginCollection.scale;
import java.awt.Image;
import java.util.*;

import marvin.MarvinPluginCollection;
import marvin.image.MarvinImage;
import marvin.io.MarvinImageIO;
import marvin.util.MarvinImageUtils;
import model.attribute.*;
import model.character.Character;
import model.character.CharacterBuilderImpl;
import utilities.Utilities;
/**
 * 
 * An utility class that allow to load resources.
 *
 */
public final class Resources {

    private static final String RES_PATH = "res" + System.getProperty("file.separator");
    private static final String IMAGE_EXTENSION = ".png";
    private static final String DEFAULT_IMAGE_NAME = "?";
    private static final String RESIZED_FOLDER = "resized_images" + System.getProperty("file.separator");
    //private static final int DEFAULT_IMAGE_WIDTH_PROPORTION = 23;
    private static final int CHARACTER_IMAGE_WIDTH_PROPORTION = 15;
    private static final String CHARACTERS_FILE_NAME = "characters.xml";

    private static Map<Character, Image> res = new HashMap<>();

    private Resources() {
    }

    /**
     * Allows to load the default image. i.e. "?"
     * @return the image.
     */
    public static Image getDefaultImage() {
        return Resources.loadAndResize(DEFAULT_IMAGE_NAME, CHARACTER_IMAGE_WIDTH_PROPORTION);
    }

    /**
     * @param name .
     * @return .
     */
    public static Image getCharacterImage(final String name) {
        Utilities.requireNonNull(name);
        Resources.checkLoaded();
        return res.get(res.keySet().stream().filter(character -> character.getName().equals(name)).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("the name does not match any character :" + name)));
    }

    /**
     * Loads images.
     * @return the images set
     */
    public static Map<String, Image> getNamesAndImages() {
        Resources.checkLoaded();
        final Map<String, Image> out = new HashMap<>();
        res.entrySet().stream().forEach(entry -> out.put(entry.getKey().getName(), entry.getValue()));
        return out;
    }
    /**
     * Loads characters.
     * @return characters'set
     */
    public static Set<Character> getCharacters() {
        Resources.checkLoaded();
        return Collections.unmodifiableSet(res.keySet());
    }

    /**
     * @throws LoadCharacterException .
     */
    public static void loadResource() throws LoadCharacterException {
//        Resources.demoPack().forEach(character -> res.put(character, 
//                Resources.loadAndResize(character.getName(), CHARACTER_IMAGE_WIDTH_PROPORTION)));
        CharacterLoader.loadCharacters(RES_PATH + CHARACTERS_FILE_NAME).forEach(character -> res.put(character, 
                Resources.loadAndResize(character.getName(), CHARACTER_IMAGE_WIDTH_PROPORTION)));
    }

    private static void checkLoaded() {
        if (res.isEmpty()) {
            throw new IllegalStateException("Resources not loaded: call loadResources method in order to get them");
        }
    }

    private static Image loadAndResize(final String name, final int proportion) {
        final MarvinImage image = MarvinImageIO.loadImage(RES_PATH + name + IMAGE_EXTENSION);
        scale(image.clone(), image, Utilities.getScreenDimension().width / proportion);
        MarvinImageIO.saveImage(image, RES_PATH + RESIZED_FOLDER + name + "_resized" + IMAGE_EXTENSION);
        return image.getBufferedImage();
    }

    private static Set<Character> demoPack() {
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
