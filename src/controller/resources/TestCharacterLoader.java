package controller.resources;

import static org.junit.Assert.fail;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Set;

import org.junit.jupiter.api.Test;

import model.attribute.AttributeFactory;
import model.attribute.Feature;
import model.attribute.Trait;
import model.character.*;
import model.character.Character;


class TestCharacterLoader {

    private static final int CHARACTERS = 24;
    private static final int GLASSES = 5;
    private static final int WHITE_HAIRS = 5;
    private static final int NMALE = 19;

    @Test
    public void testLoader() {
        assertThrows(IllegalArgumentException.class, () -> CharacterLoader.loadCharacters(null));
        assertThrows(LoadingException.class, () -> CharacterLoader.loadCharacters("prova.xml"));
        try {
            final Set<Character> characters = CharacterLoader.loadCharacters("res" + System.getProperty("file.separator") + "characters2.xml");
            final CharacterBuilderImpl builder = new CharacterBuilderImpl();

            builder.add(AttributeFactory.fromString("hairs long straight white"));
            builder.add(AttributeFactory.fromString("gender female"));
            builder.add(AttributeFactory.fromString("eyes brown"));
            builder.add(AttributeFactory.fromString("mouth big"));
            builder.add(AttributeFactory.fromString("nose small"));
            builder.setName("Susana");

            final CharacterBuilderImpl builder2 = new CharacterBuilderImpl();
            builder2.add(AttributeFactory.fromString("glasses"));
            builder2.add(AttributeFactory.fromString("gender male"));
            builder2.add(AttributeFactory.fromString("nose small"));
            builder2.setName("prova");
            final Character prova = builder2.build();

            final Character susana = builder.build();
            assertTrue(susana.getAttributes().stream().filter(a -> a.getTrait().equals(Trait.GENDER) && a.getFeatures().contains(Feature.Gender.FEMALE)).count() == 1);
            assertTrue(prova.getAttributes().stream().filter(a -> a.getTrait().equals(Trait.GENDER) && a.getFeatures().contains(Feature.Gender.MALE)).count() == 1);
            assertTrue(characters.stream().map(c -> c.getAttributes()).
                    filter(a -> a.stream().anyMatch(b -> b.getTrait().equals(Trait.GENDER)
                            && b.getFeatures().contains(Feature.Gender.MALE))).count() == NMALE);
            assertTrue(characters.size() == CHARACTERS);
            assertTrue(characters.stream().map(c -> c.getAttributes()).
                    filter(a -> a.stream().anyMatch(b -> b.getTrait().equals(Trait.HAIRS)
                            && b.getFeatures().contains(Feature.Color.WHITE))).count() == WHITE_HAIRS);
            assertTrue(characters.stream().filter(c -> c.getName().equals("Alejandro")).count() == 1);
            assertTrue(characters.contains(susana));
            assertFalse(characters.contains(prova));
            assertThrows(UnsupportedOperationException.class, () -> characters.add(prova));
            assertTrue(characters.stream().map(c -> c.getAttributes()).
                    filter(a -> a.stream().anyMatch(b -> b.getTrait().equals(Trait.HAIRS)
                            && b.getFeatures().contains(Feature.Color.WHITE))).count() == WHITE_HAIRS);
            assertTrue(characters.stream().map(c -> c.getAttributes()).
                    filter(a -> a.stream().anyMatch(b -> b.getTrait().equals(Trait.MOUSTACHE)
                            && b.getFeatures().contains(Feature.Color.BROWN))).count() == 2);
            assertTrue(characters.stream().map(c -> c.getAttributes()).
                    filter(a -> a.stream().anyMatch(b -> b.getTrait().equals(Trait.GLASSES)))
                    .count() == GLASSES);
        } catch (LoadingException e) {
            fail();
        }
    }
}
