package model;

import java.util.Collections;
import java.util.Set;
import java.util.stream.Collectors;

import utilities.Utility;

class CharacterImpl implements Character {

    private final String name;
    private final Set<Attribute> attributes;

    CharacterImpl(final String name, final Set<Attribute> attributes) {
        Utility.requireNonNull(name, attributes);
        if (attributes.isEmpty()) {
            throw new IllegalArgumentException("Characters shall have at least one Attribute");
        }
        this.name = name;
        this.attributes = attributes;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public Set<Attribute> getAttributes() {
        return Collections.unmodifiableSet(attributes);
    }

    @Override
    public boolean has(final Attribute attribute) {
        Utility.requireNonNull(attribute);
        return attributes.stream().anyMatch(attr -> attr.getTrait().equals(attribute.getTrait()) 
                && attr.getFeatures().containsAll(attribute.getFeatures()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((attributes == null) ? 0 : attributes.hashCode());
        result = prime * result + ((name == null) ? 0 : name.hashCode());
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
        final CharacterImpl other = (CharacterImpl) obj;
        if (attributes == null) {
            if (other.attributes != null) {
                return false;
            }
        } else if (!attributes.equals(other.attributes)) {
            return false;
        }
        if (name == null) {
            if (other.name != null) {
                return false;
            }
        } else if (!name.equals(other.name)) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "Name: " + name + System.lineSeparator() + "Attributes: " 
                + attributes.stream().map(a -> a.toString())
                .collect(Collectors.joining(" / "));
    }

}
