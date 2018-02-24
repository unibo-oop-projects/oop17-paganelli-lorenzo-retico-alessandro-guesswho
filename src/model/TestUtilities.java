package model;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import model.Trait.Feature;

class TestUtilities {

    @Test
    public void testAi() {
        assertThrows(IllegalArgumentException.class, () -> Ai.setAbility(null));
        assertThrows(IllegalArgumentException.class, () -> Ai.nextMove(null));
    }

    @Test
    public void testAttributes() {
        final Attribute blackShortHairs = Attributes.build(Trait.HAIRS, 
                                    Feature.Color.BLACK, Feature.Length.SHORT);
        assertTrue(blackShortHairs.equals(Attributes.valueOf("black short hairs")));
        assertTrue(blackShortHairs.equals(Attributes.fromQuestion("Does he/she have black short hairs?")));
    }

    @Test
    public void testCharacterBuilder() {
       final CharacterBuilder cBuilder = new CharacterBuilderImpl();
       assertThrows(IllegalStateException.class, () -> cBuilder.build());
       assertThrows(IllegalArgumentException.class, () -> cBuilder.setName(null));
       assertThrows(IllegalArgumentException.class, () -> cBuilder.add(null));
       cBuilder.setName("c");
       cBuilder.add(Attributes.build(Trait.HAIRS, Feature.Color.BLACK, Feature.HairStyle.CURLY));
       cBuilder.add(Attributes.build(Trait.BEARD));
       final Character c = cBuilder.build();
       assertThrows(IllegalStateException.class, () -> cBuilder.setName(""));
       assertThrows(IllegalStateException.class, () -> cBuilder.add(Attributes.build(Trait.HAT)));
       assertThrows(IllegalStateException.class, () -> cBuilder.build());
       assertTrue(c.has(Attributes.valueOf("black curly hairs")));
       assertTrue(c.has(Attributes.valueOf("a beard")));
    }

}
