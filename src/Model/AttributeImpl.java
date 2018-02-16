package Model;

import java.util.*;
import java.util.stream.Collectors;
import java.util.Set;

public class AttributeImpl implements Attribute {
    
    public static final String QUESTION_PREFIX = "Does he/she have";
    public static final String QUESTION_SUFFIX = "?";
    public static final String GENDER_QUESTION_PREFIX = "Is it a";
    
    private final Trait trait;
    private final Set<Enum<?>> features;
    
    public AttributeImpl(Trait trait, Set<Enum<?>> features) {
        this.trait = Objects.requireNonNull(trait);
        for(Enum<?> feature : features) {
            if(!trait.getPossibleFeatures().contains(feature.getClass())) {
                throw new IllegalArgumentException();
            }
        }
        this.features = features;
    }
    
    @Override
    public Trait getTrait() {
        return this.trait;
    }

    @Override
    public Set<Enum<?>> getFeatures() {
        return Collections.unmodifiableSet(features);
    }

    @Override
    public Set<String> toQuestions() {
        return features.stream()
                .map(feature -> trait.equals(Trait.GENDER) ? GENDER_QUESTION_PREFIX : QUESTION_PREFIX + 
                        " " + feature.toString().toLowerCase() + 
                        (trait.equals(Trait.GENDER) ? "" : (" " + trait.toString())) + QUESTION_SUFFIX)
                .collect(Collectors.toSet());
    }
    
    @Override
    public boolean isSubAttributeOf(Attribute other) {
        return trait.equals(other.getTrait()) && features.containsAll(other.getFeatures()) ?
                true : false;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((features == null) ? 0 : features.hashCode());
        result = prime * result + ((trait == null) ? 0 : trait.hashCode());
        return result;
    }
    

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        AttributeImpl other = (AttributeImpl) obj;
        if (features == null) {
            if (other.features != null)
                return false;
        } else if (!features.equals(other.features))
            return false;
        if (trait != other.trait)
            return false;
        return true;
    }
    

    @Override
    public String toString() {
        return features.stream().map(feature -> feature.toString().toLowerCase())
                .collect(Collectors.joining(", ")) + " " + trait.toString();
    }
    
}
