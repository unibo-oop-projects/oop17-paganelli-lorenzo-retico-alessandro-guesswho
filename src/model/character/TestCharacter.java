package model.character;

import static model.attribute.feature.PhysicalFeature.*;
import static model.attribute.feature.Trait.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;
import org.junit.jupiter.api.Test;
import model.attribute.*;

class TestCharacter {

    @Test
    public void testCharacter() {
        final Attribute rufyHairs = AttributeFactory.from(HAIRS, Color.BLACK, Length.SHORT);
        //assertThrows(IllegalArgumentException.class, () -> new CharacterImpl("null", null));
        final Character rufy = new CharacterImpl(new HashSet<>(Arrays.asList(rufyHairs, 
                AttributeFactory.from(GENDER, Gender.MALE), AttributeFactory.from(HAT), AttributeFactory.from(NAME, "Rufy"))));
        assertTrue(rufy.has(rufyHairs));
        assertTrue(rufy.has(AttributeFactory.from(HAIRS, Color.BLACK)));
        assertTrue(rufy.has(AttributeFactory.from(HAT)));
        assertTrue(rufy.has(AttributeFactory.from(GENDER, Gender.MALE)));
        assertFalse(rufy.has(AttributeFactory.from(GLASSES)));
        System.out.println("Test Character" + System.lineSeparator() + rufy + System.lineSeparator());
    }

}
