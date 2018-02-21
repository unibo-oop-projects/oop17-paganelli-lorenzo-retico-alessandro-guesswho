package Model;

import static org.junit.Assert.fail;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.*;
import Model.Trait.Feature;
import Utilities.Attributes;

class TestModel {
    
    Set<Character> demoPack() {
        Attribute rufyHairs = Attributes.build(Trait.HAIRS, Feature.Color.BLACK, Feature.Length.SHORT);
        Character rufy = new CharacterImpl("rufy", 
                new HashSet<>(Arrays.asList(rufyHairs, Attributes.build(Trait.GENDER, Feature.Gender.MALE), 
                        Attributes.valueOf("a hat"))));
        Attribute zoroHairs = Attributes.build(Trait.HAIRS, Feature.Color.GREEN, Feature.Length.SHORT);
        Character zoro = new CharacterImpl("zoro", 
                new HashSet<>(Arrays.asList(zoroHairs, Attributes.build(Trait.GENDER, Feature.Gender.MALE))));
        Attribute robinHairs = Attributes.build(Trait.HAIRS, Feature.Color.BLACK, 
                Feature.Length.LONG, Feature.HairStyle.STRAIGHT);
        Character robin = new CharacterImpl("robin", 
                new HashSet<>(Arrays.asList(robinHairs, 
                        Attributes.build(Trait.GENDER, Feature.Gender.FEMALE), Attributes.valueOf("glasses"))));
        return new HashSet<>(Arrays.asList(rufy, zoro, robin));
    }
    
    @Test
    void testAttribute() {
        try {
            new AttributeImpl(null, null);
            fail();
        } catch(NullPointerException e) {
        }
        Attribute rufyHairs = Attributes.build(Trait.HAIRS, Feature.Color.BLACK, Feature.Length.SHORT);
        assertTrue(rufyHairs.getTrait().equals(Trait.HAIRS));
        assertTrue(rufyHairs.getFeatures().contains(Feature.Color.BLACK));
        assertTrue(rufyHairs.getFeatures().contains(Feature.Length.SHORT));
        assertFalse(rufyHairs.getFeatures().contains(Feature.HairStyle.CURLY));
        Attribute rufyHairs2 = Attributes.build(Trait.HAIRS, Feature.Color.BLACK, Feature.Length.SHORT);
        assertTrue(rufyHairs.equals(rufyHairs2));
        assertTrue(rufyHairs.isSubAttributeOf(Attributes.build(Trait.HAIRS, Feature.Color.BLACK)));
        assertFalse(Attributes.build(Trait.HAIRS, Feature.Color.BLACK).isSubAttributeOf(rufyHairs));
    }
    
    @Test
    void testCharacter() {
        Attribute rufyHairs = Attributes.build(Trait.HAIRS, Feature.Color.BLACK, Feature.Length.SHORT);
        try {
            new CharacterImpl(null, new HashSet<>(Arrays.asList(rufyHairs)));
            fail();
        } catch(NullPointerException e) {
        }
        try {
            new CharacterImpl("null", null);
            fail();
        } catch(NullPointerException e) {
        }
        Character rufy = new CharacterImpl("rufy", 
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
    void testPlayer() {
        try {
            new PlayerImpl(null, 1);
            fail();
        } catch (NullPointerException e) { 
        }
        Attribute rufyHairs = Attributes.build(Trait.HAIRS, Feature.Color.BLACK, Feature.Length.SHORT);
        Character rufy = new CharacterImpl("rufy", 
                new HashSet<>(Arrays.asList(rufyHairs, Attributes.build(Trait.GENDER, Feature.Gender.MALE), 
                        Attributes.valueOf("a hat"))));
        Attribute zoroHairs = Attributes.build(Trait.HAIRS, Feature.Color.GREEN, Feature.Length.SHORT);
        Character zoro = new CharacterImpl("zoro", 
                new HashSet<>(Arrays.asList(zoroHairs, Attributes.build(Trait.GENDER, Feature.Gender.MALE))));
        Attribute robinHairs = Attributes.build(Trait.HAIRS, Feature.Color.BLACK, 
                Feature.Length.LONG, Feature.HairStyle.STRAIGHT);
        Character robin = new CharacterImpl("robin", 
                new HashSet<>(Arrays.asList(robinHairs, 
                        Attributes.build(Trait.GENDER, Feature.Gender.FEMALE), Attributes.valueOf("glasses"))));
        try {
            new PlayerImpl(new HashSet<>(), 1);
            fail();
        } catch (IllegalArgumentException e) {
        }
        
        Player p = new PlayerImpl(new HashSet<>(Arrays.asList(rufy, zoro, robin)), 3);
        try {
            p.getSelected();
            fail();
        } catch(IllegalStateException e) {
        } 
        try {
            p.select(null);
            fail();
        } catch (IllegalArgumentException e) { 
        }
        p.select("rufy");
        try {
            p.select("robin");
            fail();
        } catch (IllegalStateException e) {
        }
        p.decreaseAttempts();
        assertEquals(2, p.getRemainingAttempts());
        System.out.println("Test Player");
        System.out.println("Selected: " + System.lineSeparator() + p.getSelected());
        System.out.println("Availables: " + System.lineSeparator() + p.getAvailables());
        assertTrue(p.getSelected().equals(rufy));
        assertTrue(p.getAvailables().equals(new HashSet<>(Arrays.asList(rufy, zoro, robin))));
        p.filter(Attributes.build(Trait.HAIRS, Feature.Length.SHORT), true);
        System.out.println("Filter from short hairs: ");
        System.out.println("Availables: " + System.lineSeparator() + p.getAvailables());
        assertTrue(p.getAvailables().contains(rufy) && p.getAvailables().contains(zoro));
        p.remove("zoro");
        System.out.println("Remove zoro: ");
        System.out.println("Availables: " + System.lineSeparator() + p.getAvailables() + System.lineSeparator());
    }

    
    @Test
    void testAi() {
        try {
            Ai.setDifficulty(null);
            fail();
        } catch (NullPointerException e) {
        }
        try {
            Ai.play(null);
            fail();
        } catch (NullPointerException e) {
        }
        Player p = new PlayerImpl(this.demoPack(), 1);
        System.out.println("Test Ai" + System.lineSeparator() + "Normal mode: " + Ai.play(p));
        Ai.setDifficulty(Ai.Difficulty.HARD);
        System.out.println("Master mode: " + Ai.play(p) + System.lineSeparator());
    }
 
}
