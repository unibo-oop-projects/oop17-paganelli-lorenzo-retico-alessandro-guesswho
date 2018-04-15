//package controller.resources;
//
//import static org.junit.Assert.fail;
//import static org.junit.jupiter.api.Assertions.*;
//import java.io.IOException;
//import java.net.URISyntaxException;
//import java.util.Set;
//import javax.xml.parsers.ParserConfigurationException;
//import org.junit.jupiter.api.Test;
//import org.xml.sax.SAXException;
//import controller.gameoptions.Pack;
//import model.attribute.*;
//import model.attribute.feature.Trait;
//import model.character.*;
//import model.character.Character;
//import static model.attribute.feature.PhysicalFeature.*;
//import static model.attribute.feature.Trait.*;
//
//class TestCharacterLoader {
//
//    private static final int CHARACTERS = 24;
//    private static final int GLASSES = 5;
//    private static final int WHITE_HAIRS = 5;
//    private static final int NMALE = 19;
//
//    @Test
//    public void testLoader() {
//        assertThrows(IllegalArgumentException.class, () -> CharacterLoader.loadCharacters(null));
//        assertThrows(Exception.class, () -> CharacterLoader.loadCharacters("prova.xml"));
//        try {
//            final Set<Character> characters = CharacterLoader.loadCharacters(Pack.CLASSIC.toString());
//            final CharacterBuilder builder = new CharacterBuilder();
//
//            builder.add(AttributeFactory.from(HAIRS, Color.WHITE, Length.LONG, HairStyle.STRAIGHT));
//            builder.add(AttributeFactory.from(GENDER, Gender.FEMALE));
//            builder.add(AttributeFactory.from(EYES, EyeColor.BROWN));
//            builder.add(AttributeFactory.fromString(MOUTH, Dimension.BIG));
//            builder.add(AttributeFactory.fromString(NOSE"nose small"));
//            builder.setName("Susana");
//
//            final CharacterBuilder builder2 = new CharacterBuilder();
//            builder2.add(AttributeFactory.fromString(GLASSES"glasses"));
//            builder2.add(AttributeFactory.fromString(GENDER"gender male"));
//            builder2.add(AttributeFactory.fromString(NOSE"nose small"));
//            builder2.setName("prova");
//            final Character prova = builder2.build();
//
//            final Character susana = builder.build();
//            assertTrue(susana.getAttributes().stream().filter(a -> a.getTrait().equals(Trait.GENDER) && a.getFeatures().contains(Feature.Domain.FEMALE)).count() == 1);
//            assertTrue(prova.getAttributes().stream().filter(a -> a.getTrait().equals(Trait.GENDER) && a.getFeatures().contains(Feature.Domain.MALE)).count() == 1);
//            assertTrue(characters.stream().map(c -> c.getAttributes()).
//                    filter(a -> a.stream().anyMatch(b -> b.getTrait().equals(Trait.GENDER)
//                            && b.getFeatures().contains(Feature.Domain.MALE))).count() == NMALE);
//            assertTrue(characters.size() == CHARACTERS);
//            assertTrue(characters.stream().map(c -> c.getAttributes()).
//                    filter(a -> a.stream().anyMatch(b -> b.getTrait().equals(Trait.HAIRS)
//                            && b.getFeatures().contains(Feature.Domain.WHITE))).count() == WHITE_HAIRS);
//            assertTrue(characters.stream().filter(c -> c.getName().equals("Alejandro")).count() == 1);
//            assertTrue(characters.contains(susana));
//            assertFalse(characters.contains(prova));
//            assertThrows(UnsupportedOperationException.class, () -> characters.add(prova));
//            assertTrue(characters.stream().map(c -> c.getAttributes()).
//                    filter(a -> a.stream().anyMatch(b -> b.getTrait().equals(Trait.HAIRS)
//                            && b.getFeatures().contains(Feature.Domain.WHITE))).count() == WHITE_HAIRS);
//            assertTrue(characters.stream().map(c -> c.getAttributes()).
//                    filter(a -> a.stream().anyMatch(b -> b.getTrait().equals(Trait.MOUSTACHE)
//                            && b.getFeatures().contains(Feature.Domain.BROWN))).count() == 2);
//            assertTrue(characters.stream().map(c -> c.getAttributes()).
//                    filter(a -> a.stream().anyMatch(b -> b.getTrait().equals(Trait.GLASSES)))
//                    .count() == GLASSES);
//        } catch (IOException | SAXException | ParserConfigurationException | URISyntaxException e) {
//            fail();
//        }
//    }
//}
