package Utilities;

import static org.junit.Assert.fail;
import static org.junit.jupiter.api.Assertions.*;
import Model.*;
import Model.Character;
import Model.Trait.Feature;

import org.junit.jupiter.api.Test;

class TestUtilities {
    
    @Test
    void testAttributes() {
        try {
            Attributes.build(null, Feature.Color.BLACK);
            fail();
        } catch (NullPointerException e) {
        }
        try {
            Attributes.build(null, Feature.Color.BLACK);
            fail();
        } catch (NullPointerException e) {
        }
        Attribute blackShortHairs = Attributes.build(Trait.HAIRS, 
                                    Feature.Color.BLACK, Feature.Length.SHORT);
        assertTrue(blackShortHairs.equals(Attributes.valueOf("black short hairs")));
        assertTrue(blackShortHairs.equals(Attributes.fromQuestion("Does he/she have black short hairs?")));
    }

}
