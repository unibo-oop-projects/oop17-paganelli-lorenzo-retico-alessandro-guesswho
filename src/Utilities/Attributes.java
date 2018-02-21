package Utilities;

import java.util.*;
import java.util.stream.Collectors;
import Model.*;
import Model.Trait.Feature;

public class Attributes {
    
    public static Attribute build(final Trait trait, final Set<Enum<?>> features) {
        return new AttributeImpl(Objects.requireNonNull(trait), 
                                Objects.requireNonNull(features));
    }
    
    public static Attribute build(final Trait trait, final Enum<?>... features) {
        return Attributes.build(trait, new HashSet<>(Arrays.asList(features)));
    }
    
    public static Attribute fromQuestion(final String question) {
        return Attributes.valueOf(question.replace(Messages.QUESTION_SUFFIX, "")
                .replace(Messages.QUESTION_PREFIX, "")
                .replace(Messages.GENDER_QUESTION_PREFIX, ""));
    }
    
    public static Attribute valueOf(final String attribute) {
        System.out.println(attribute);
        switch(attribute) {
            case "male" : return Attributes.build(Trait.GENDER, Feature.Gender.MALE);
            case "female" : return Attributes.build(Trait.GENDER, Feature.Gender.FEMALE);
            default : {
                Trait trait = Attributes.getTrait(attribute);
                return Attributes.build(trait, Attributes.getFeatures(attribute, trait));
            }
        }
    }
    
    private static Trait getTrait(final String attribute) {
        return Arrays.stream(Trait.values()).filter(trait -> attribute.contains(trait.toString()))
            .findFirst().orElseThrow(() -> new IllegalArgumentException());
    }
    
    private static Set<Enum<?>> getFeatures(final String features, final Trait trait) {
        return trait.getPossibleFeatures().stream()
            .flatMap(possibleFeature -> Arrays.stream((Enum<?>[])possibleFeature.getEnumConstants()))
            .filter(feature -> features.contains(feature.toString().toLowerCase()))
            .collect(Collectors.toSet());
    }

}
