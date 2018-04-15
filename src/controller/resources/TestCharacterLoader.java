package controller.resources;

import static org.junit.Assert.fail;
import static org.junit.jupiter.api.Assertions.*;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Set;
import javax.xml.parsers.ParserConfigurationException;
import org.junit.jupiter.api.Test;
import org.xml.sax.SAXException;
import controller.gameoptions.Pack;
import model.attribute.*;
import model.attribute.feature.PhysicalFeature;
import model.attribute.feature.Trait;
import model.character.*;
import model.character.Character;
import static model.attribute.feature.PhysicalFeature.*;
import static model.attribute.feature.Trait.*;

class TestCharacterLoader {

    private static final int CHARACTERS = 24;
    private static final int NGLASSES = 5;
    private static final int WHITE_HAIRS = 5;
    private static final int NMALE = 19;

    @Test
    public void testClassicPack() {
        try {

            final Set<Character> characters = CharacterLoader.loadCharacters(Pack.CLASSIC.toString());
            final CharacterBuilder builder = new CharacterBuilder();

            builder.add(AttributeFactory.from(HAIRS, Color.WHITE, Length.LONG, HairStyle.STRAIGHT));
            builder.add(AttributeFactory.from(GENDER, Gender.FEMALE));
            builder.add(AttributeFactory.from(EYES, EyeColor.BROWN));
            builder.add(AttributeFactory.from(MOUTH, Dimension.BIG));
            builder.add(AttributeFactory.from(NOSE, Dimension.SMALL));
            builder.add(AttributeFactory.from(NAME, "Susana"));

            final Character susana = builder.build();
            assertTrue(susana.getAttributes().stream().filter(a -> a.getTrait().equals(Trait.GENDER) && a.getFeatures().contains(PhysicalFeature.Gender.FEMALE)).count() == 1);
            assertTrue(characters.stream().map(c -> c.getAttributes()).
                    filter(a -> a.stream().anyMatch(b -> b.getTrait().equals(Trait.GENDER)
                            && b.getFeatures().contains(PhysicalFeature.Gender.MALE))).count() == NMALE);
            assertTrue(characters.size() == CHARACTERS);
            assertTrue(characters.stream().map(c -> c.getAttributes()).
                    filter(a -> a.stream().anyMatch(b -> b.getTrait().equals(Trait.HAIRS)
                            && b.getFeatures().contains(PhysicalFeature.Color.WHITE))).count() == WHITE_HAIRS);
            assertTrue(characters.stream().filter(c -> c.getName().equals("Alejandro")).count() == 1);
            assertTrue(characters.contains(susana));
            assertTrue(characters.stream().map(c -> c.getAttributes()).
                    filter(a -> a.stream().anyMatch(b -> b.getTrait().equals(Trait.HAIRS)
                            && b.getFeatures().contains(PhysicalFeature.Color.WHITE))).count() == WHITE_HAIRS);
            assertTrue(characters.stream().map(c -> c.getAttributes()).
                    filter(a -> a.stream().anyMatch(b -> b.getTrait().equals(Trait.MOUSTACHE)
                            && b.getFeatures().contains(PhysicalFeature.Color.BROWN))).count() == 2);
            assertTrue(characters.stream().map(c -> c.getAttributes()).
                    filter(a -> a.stream().anyMatch(b -> b.getTrait().equals(Trait.GLASSES)))
                    .count() == NGLASSES);
        } catch (IOException | SAXException | ParserConfigurationException | URISyntaxException e) {
            fail();
        }
    }

    @Test
    public void testException() {
        assertThrows(IllegalArgumentException.class, () -> CharacterLoader.loadCharacters(null));
        assertThrows(Exception.class, () -> CharacterLoader.loadCharacters("prova.xml"));
    }
 
    @Test
    public void testSequentialLoading() {
        try {
            final Set<Character> classic = CharacterLoader.loadCharacters(Pack.CLASSIC.toString());
            final Set<Character> pulpfiction = CharacterLoader.loadCharacters(Pack.PULP_FICTION.toString());
            assertTrue(classic.stream().anyMatch(c -> !pulpfiction.contains(c)));
            assertTrue(classic.containsAll(CharacterLoader.loadCharacters(Pack.CLASSIC.toString())));
        } catch (Exception e) {
            fail();
        }
    }

    @Test
    public void testAddingCharacter() {
        try {
            final Set<Character> characters = CharacterLoader.loadCharacters(Pack.PULP_FICTION.toString());
            final CharacterBuilder builder2 = new CharacterBuilder();

            builder2.add(AttributeFactory.from(GENDER, Gender.MALE));
            builder2.add(AttributeFactory.from(NOSE, Dimension.SMALL));
            builder2.add(AttributeFactory.from(GLASSES));
            builder2.add(AttributeFactory.from(NAME, "prova"));

            final Character prova = builder2.build();

            assertTrue(prova.getAttributes().stream().filter(a -> a.getTrait().equals(Trait.GENDER) && a.getFeatures().contains(PhysicalFeature.Gender.MALE)).count() == 1);
            assertThrows(UnsupportedOperationException.class, () -> characters.add(prova));
            assertFalse(characters.contains(prova));
        } catch (Exception e) {
            fail();
        }
    }
}
