package model.player;

import static model.attribute.feature.PhysicalFeature.*;
import static model.attribute.feature.Trait.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;
import org.junit.jupiter.api.Test;
import controller.resources.Resources;
import model.attribute.*;
import model.character.*;
import model.character.Character;

class TestPlayer {

    @Test
    public void testPlayer() {
        //assertThrows(IllegalArgumentException.class, () -> new PlayerImpl(Resources.getCharacters(), null));
        //assertThrows(IllegalArgumentException.class, () -> new PlayerImpl(null, 1));
        assertThrows(IllegalArgumentException.class, () -> new PlayerImpl(new HashSet<>(), 1));
        final Player p = new PlayerImpl(Resources.getCharacters(), 3);
        assertThrows(IllegalStateException.class, () -> p.getSelected());
        assertThrows(IllegalArgumentException.class, () -> p.select(null));
        p.select("rufy");
        assertThrows(IllegalStateException.class, () -> p.select("robin"));
        p.decreaseAttempts();
        assertEquals(2, p.getRemainingAttempts());
        System.out.println("Test Player");
        System.out.println("Selected: " + System.lineSeparator() + p.getSelected());
        System.out.println("Availables: " + System.lineSeparator() + p.getRemaining());
        final Attribute rufyHairs = AttributeFactory.from(HAIRS, Color.BLACK, Length.SHORT);
        final Character rufy = new CharacterBuilder().addAll(rufyHairs, AttributeFactory.from(GENDER, Gender.MALE), 
                AttributeFactory.from(HAT)).build();
        assertTrue(p.getSelected().equals(rufy));
        assertTrue(p.getRemaining().equals(Resources.getCharacters()));
        p.filter(AttributeFactory.from(HAIRS, Length.SHORT), true);
        System.out.println("Filter from short hairs: ");
        System.out.println("Availables: " + System.lineSeparator() + p.getRemaining());
        final Attribute zoroHairs = AttributeFactory.from(HAIRS, Color.GREEN, Length.SHORT);
        final Character zoro = new CharacterBuilder().addAll(zoroHairs, AttributeFactory.from(GENDER, Gender.MALE)).build();
        assertTrue(p.getRemaining().contains(rufy) && p.getRemaining().contains(zoro));
    }

}
