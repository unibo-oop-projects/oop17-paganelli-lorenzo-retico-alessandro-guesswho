package model;

import static org.junit.jupiter.api.Assertions.*;
import static model.attribute.feature.PhysicalFeature.*;
import static model.attribute.feature.Trait.*;
import org.junit.jupiter.api.Test;
import model.ai.*;
import model.attribute.*;
import model.character.*;
import model.character.Character;

class TestUtilities {

    @Test
    public void testAi() {
        assertThrows(IllegalArgumentException.class, () -> new Ai(Ability.ADVANCED).apply(null));
    }

    @Test
    public void testAttributeFactory() {
        final Attribute blackShortHairs = AttributeFactory.from(HAIRS, Color.BLACK, Length.SHORT);
        assertTrue(blackShortHairs.equals(AttributeFactory.from(HAIRS, Color.BLACK, Length.SHORT)));
    }

    @Test
    public void testCharacterBuilder() {
       final CharacterBuilder cBuilder = new CharacterBuilder();
       assertThrows(IllegalStateException.class, () -> cBuilder.build());
       //assertThrows(IllegalArgumentException.class, () -> cBuilder.setName(null));
       //assertThrows(IllegalArgumentException.class, () -> cBuilder.add(null));
       cBuilder.add(AttributeFactory.from(HAIRS, Color.BLACK, HairStyle.CURLY));
       cBuilder.add(AttributeFactory.from(BEARD));
       cBuilder.add(AttributeFactory.from(NAME, "test"));
       final Character c = cBuilder.build();
       assertThrows(IllegalStateException.class, () -> cBuilder.add(AttributeFactory.from(HAT)));
       assertThrows(IllegalStateException.class, () -> cBuilder.build());
       assertTrue(c.has(AttributeFactory.from(HAIRS, Color.BLACK, HairStyle.CURLY)));
       assertTrue(c.has(AttributeFactory.from(BEARD)));
    }

}
