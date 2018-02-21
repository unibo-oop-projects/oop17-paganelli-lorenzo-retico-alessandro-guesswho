package model;

import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import model.Trait.Feature;

class TestUtilities {

    @Test
    public void testAttributes() {
        final Attribute blackShortHairs = Attributes.build(Trait.HAIRS, 
                                    Feature.Color.BLACK, Feature.Length.SHORT);
        assertTrue(blackShortHairs.equals(Attributes.valueOf("black short hairs")));
        assertTrue(blackShortHairs.equals(Attributes.fromQuestion("Does he/she have black short hairs?")));
    }

}
