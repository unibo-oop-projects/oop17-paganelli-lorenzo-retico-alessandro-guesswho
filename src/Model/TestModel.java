package Model;

import static org.junit.Assert.fail;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.*;
import Model.Trait.Feature;
import Model.Trait.Feature.Gender;
import Utilities.Attributes;

class TestModel {
    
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
        assertTrue(rufy.has(Trait.HAT));
        assertTrue(rufy.is(Gender.MALE));
        assertFalse(rufy.has(Trait.GLASSES));
        System.out.println(rufy);
    }
 
}
