package model;

import java.util.Collections;
import java.util.Set;
import java.util.stream.Collectors;

import utilities.Messages;
import utilities.ToString;
import utilities.Utility;

import java.util.Locale;

class AttributeImpl implements Attribute {

    private final Trait trait;
    private final Set<Enum<?>> features;

    AttributeImpl(final Trait trait, final Set<Enum<?>> features) {
        Utility.requireNonNull(trait, features);
        if (features.stream().anyMatch(feature -> !trait.getPossibleFeatures().contains(feature.getClass()))) {
            throw new IllegalArgumentException("not supported features");
        }
        this.trait = trait;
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
        return features.stream().map(feature -> 
                (trait.equals(Trait.GENDER) ? Messages.GENDER_QUESTION_PREFIX : Messages.QUESTION_PREFIX) 
                + this.getArticle() + feature.toString().toLowerCase(Locale.ITALIAN) 
                + (trait.equals(Trait.GENDER) ? "" : (" " + trait.toString())) + Messages.QUESTION_SUFFIX)
                .collect(Collectors.toSet());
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
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final AttributeImpl other = (AttributeImpl) obj;
        if (features == null) {
            if (other.features != null) {
                return false;
            }
        } else if (!features.equals(other.features)) {
            return false;
        }
        return trait != other.trait ? false : true;
    }

    @Override
    public String toString() {
        return this.getArticle() + features.stream().map(feature -> feature.toString().toLowerCase(Locale.ITALIAN))
                .collect(Collectors.joining(", ")) + " " + trait.toString();
    }

    private String getArticle() {
        return trait.getDeclaringClass().isAnnotationPresent(ToString.class)
                ? trait.getDeclaringClass().getAnnotation(ToString.class).article() + " "
                : "";
    }

}
