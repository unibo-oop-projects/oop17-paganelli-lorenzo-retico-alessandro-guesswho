package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.Test;
import model.Trait.Feature;

class TestModel {

    private static final String RUFY = "rufy";

    public Set<Character> demoPack() {
        final Attribute rufyHairs = Attributes.build(Trait.HAIRS, Feature.Color.BLACK, Feature.Length.SHORT);
        final Character rufy = new CharacterImpl(RUFY, 
                new HashSet<>(Arrays.asList(rufyHairs, Attributes.build(Trait.GENDER, Feature.Gender.MALE), 
                        Attributes.valueOf("a hat"))));
        final Attribute zoroHairs = Attributes.build(Trait.HAIRS, Feature.Color.GREEN, Feature.Length.SHORT);
        final Character zoro = new CharacterImpl("zoro", 
                new HashSet<>(Arrays.asList(zoroHairs, Attributes.build(Trait.GENDER, Feature.Gender.MALE))));
        final Attribute robinHairs = Attributes.build(Trait.HAIRS, Feature.Color.BLACK, 
                Feature.Length.LONG, Feature.HairStyle.STRAIGHT);
        final Character robin = new CharacterImpl("robin", 
                new HashSet<>(Arrays.asList(robinHairs, 
                        Attributes.build(Trait.GENDER, Feature.Gender.FEMALE), Attributes.valueOf("glasses"))));
        return new HashSet<>(Arrays.asList(rufy, zoro, robin));
    }

    @Test
    public void testAttribute() {
        assertThrows(IllegalArgumentException.class, () -> new AttributeImpl(null, null));
        final Attribute rufyHairs = Attributes.build(Trait.HAIRS, Feature.Color.BLACK, Feature.Length.SHORT);
        assertTrue(rufyHairs.getTrait().equals(Trait.HAIRS));
        assertTrue(rufyHairs.getFeatures().contains(Feature.Color.BLACK));
        assertTrue(rufyHairs.getFeatures().contains(Feature.Length.SHORT));
        assertFalse(rufyHairs.getFeatures().contains(Feature.HairStyle.CURLY));
        final Attribute rufyHairs2 = Attributes.build(Trait.HAIRS, Feature.Color.BLACK, Feature.Length.SHORT);
        assertTrue(rufyHairs.equals(rufyHairs2));
        assertTrue(rufyHairs.isSubAttributeOf(Attributes.build(Trait.HAIRS, Feature.Color.BLACK)));
        assertFalse(Attributes.build(Trait.HAIRS, Feature.Color.BLACK).isSubAttributeOf(rufyHairs));
    }

    @Test
    public void testCharacter() {
        final Attribute rufyHairs = Attributes.build(Trait.HAIRS, Feature.Color.BLACK, Feature.Length.SHORT);
        assertThrows(IllegalArgumentException.class, 
                () -> new CharacterImpl(null, new HashSet<>(Arrays.asList(rufyHairs))));
        assertThrows(IllegalArgumentException.class, () -> new CharacterImpl("null", null));
        final Character rufy = new CharacterImpl("rufy", 
                            new HashSet<>(Arrays.asList(rufyHairs, Attributes.valueOf("male"), 
                                    Attributes.valueOf("a hat"))));
        assertTrue(rufy.getName().equals("rufy"));
        assertTrue(rufy.has(rufyHairs));
        assertTrue(rufy.has(Attributes.valueOf("black hairs")));
        assertTrue(rufy.has(Attributes.build(Trait.HAT)));
        assertTrue(rufy.has(Attributes.valueOf("male")));
        assertFalse(rufy.has(Attributes.build(Trait.GLASSES)));
        System.out.println("Test Character" + System.lineSeparator() + rufy + System.lineSeparator());
    }

    @Test
    public void testPlayer() {
        assertThrows(IllegalArgumentException.class, () -> new PlayerImpl(this.demoPack(), null));
        assertThrows(IllegalArgumentException.class, () -> new PlayerImpl(null, 1));
        assertThrows(IllegalArgumentException.class, () -> new PlayerImpl(new HashSet<>(), 1));
        final Player p = new PlayerImpl(this.demoPack(), 3);
        assertThrows(IllegalStateException.class, () -> p.getSelected());
        assertThrows(IllegalArgumentException.class, () -> p.select(null));
        p.select(RUFY);
        assertThrows(IllegalStateException.class, () -> p.select("robin"));
        p.decreaseAttempts();
        assertEquals(2, p.getRemainingAttempts());
        System.out.println("Test Player");
        System.out.println("Selected: " + System.lineSeparator() + p.getSelected());
        System.out.println("Availables: " + System.lineSeparator() + p.getAvailables());
        final Attribute rufyHairs = Attributes.build(Trait.HAIRS, Feature.Color.BLACK, Feature.Length.SHORT);
        final Character rufy = new CharacterImpl(RUFY, 
                new HashSet<>(Arrays.asList(rufyHairs, Attributes.build(Trait.GENDER, Feature.Gender.MALE), 
                        Attributes.valueOf("a hat"))));
        assertTrue(p.getSelected().equals(rufy));
        assertTrue(p.getAvailables().equals(this.demoPack()));
        p.filter(Attributes.build(Trait.HAIRS, Feature.Length.SHORT), true);
        System.out.println("Filter from short hairs: ");
        System.out.println("Availables: " + System.lineSeparator() + p.getAvailables());
        final Attribute zoroHairs = Attributes.build(Trait.HAIRS, Feature.Color.GREEN, Feature.Length.SHORT);
        final Character zoro = new CharacterImpl("zoro", 
                new HashSet<>(Arrays.asList(zoroHairs, Attributes.build(Trait.GENDER, Feature.Gender.MALE))));
        assertTrue(p.getAvailables().contains(rufy) && p.getAvailables().contains(zoro));
        p.remove("zoro");
        System.out.println("Remove zoro: ");
        System.out.println("Availables: " + System.lineSeparator() + p.getAvailables() + System.lineSeparator());
    }

    @Test
    public void testAi() {
        assertThrows(IllegalArgumentException.class, () -> Ai.setDifficulty(null));
        assertThrows(IllegalArgumentException.class, () -> Ai.play(null));
        final Player p = new PlayerImpl(this.demoPack(), 1);
        System.out.println("Test Ai" + System.lineSeparator() + "Normal mode: " + Ai.play(p));
        Ai.setDifficulty(Ai.Difficulty.HARD);
        System.out.println("Master mode: " + Ai.play(p) + System.lineSeparator());
    }
 
}
