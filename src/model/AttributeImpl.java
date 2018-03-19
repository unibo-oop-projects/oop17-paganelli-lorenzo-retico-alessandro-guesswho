package model;

import java.util.Collections;
import java.util.Set;
import java.util.stream.Collectors;

import utilities.Messages;
import utilities.ToString;
import utilities.Utilities;

import java.util.Locale;
import java.util.Objects;

class AttributeImpl implements Attribute {

    private final Trait trait;
    private final Set<Enum<?>> features;

    AttributeImpl(final Trait trait, final Set<Enum<?>> features) {
        Utilities.requireNonNull(trait, features);
        if (features.stream().anyMatch(feature -> !trait.getPossibleFeatures().contains(feature.getClass()))) {
            throw new IllegalArgumentException("Not supported features");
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
    public String toString() {
        return this.getArticle() + features.stream().map(feature -> feature.toString().toLowerCase(Locale.ITALIAN))
                .collect(Collectors.joining(", ")) + " " + trait.toString();
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.trait, this.features);
    }

    @Override
    public boolean equals(final Object obj) {
        return obj instanceof Attribute ? trait.equals(((Attribute) obj).getTrait()) 
                && features.equals(((Attribute) obj).getFeatures()) : false;
    }

    private String getArticle() {
        return trait.getDeclaringClass().isAnnotationPresent(ToString.class)
                ? trait.getDeclaringClass().getAnnotation(ToString.class).article() + " "
                : "";
    }

}
