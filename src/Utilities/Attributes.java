package Utilities;

import java.util.*;
import Model.*;
import Model.Trait.Feature;

public class Attributes {
    
    public static Attribute build(Trait trait, Set<Enum<?>> features) {
        return new AttributeImpl(Objects.requireNonNull(trait), 
                                Objects.requireNonNull(features));
    }
    
    public static Attribute build(Trait trait, Enum<?>... features) {
        return Attributes.build(trait, new HashSet<>(Arrays.asList(features)));
    }
    
    public static Attribute fromQuestion(String question) {
        return Attributes.valueOf(question.replace(AttributeImpl.QUESTION_SUFFIX, "")
                .replace(AttributeImpl.QUESTION_PREFIX, "")
                .replace(AttributeImpl.GENDER_QUESTION_PREFIX, ""));
    }
    
    public static Attribute valueOf(String attribute) {
        if(attribute.equals("male")) {
            return Attributes.build(Trait.GENDER, Feature.Gender.MALE);
        }
        if(attribute.equals("female")) {
            return Attributes.build(Trait.GENDER, Feature.Gender.FEMALE);
        }
        Trait trait = Attributes.getTrait(attribute);
        return Attributes.build(trait, Attributes.getFeatures(attribute, trait));
    }
    
    private static Trait getTrait(String attribute) {
        for(Trait trait : Trait.values()) {
            if(attribute.contains(trait.toString().toLowerCase())) {
                attribute = attribute.replace(trait.toString().toLowerCase(), "")
                                        .replace(trait.article(), "");
                return trait;
            }
        }
        throw new IllegalArgumentException();
    }
    
    private static Set<Enum<?>> getFeatures(String features, Trait trait) {
        Set<Enum<?>> out = new HashSet<>();
        for(Class<?> possibleFeature : trait.getPossibleFeatures()) {
            for(Object feature : possibleFeature.getEnumConstants()) {
                if(feature instanceof Enum<?> && features.contains(feature.toString().toLowerCase())) {
                    out.add((Enum<?>) feature);
                    features = features.replace(feature.toString().toLowerCase(), "");
                }
            }
        }
        return out;
    }

}
