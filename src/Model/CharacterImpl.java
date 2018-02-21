package Model;

import java.util.*;
import java.util.stream.Collectors;

public class CharacterImpl implements Character {
    
    private static final int MINIMUM_ATTRIBUTES = 1;
    
    private final String name;
    private final Set<Attribute> attributes;
    
    public CharacterImpl(final String name, Set<Attribute> attributes) {
        if(attributes.size() < MINIMUM_ATTRIBUTES) {
            throw new IllegalArgumentException();
        }
        this.name = Objects.requireNonNull(name);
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
    public boolean has(Attribute attribute) {
        return attributes.stream().anyMatch(attr -> attr.isSubAttributeOf(attribute));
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
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        CharacterImpl other = (CharacterImpl) obj;
        if (attributes == null) {
            if (other.attributes != null)
                return false;
        } else if (!attributes.equals(other.attributes))
            return false;
        if (name == null) {
            if (other.name != null)
                return false;
        } else if (!name.equals(other.name))
            return false;
        return true;
    }
    
    @Override
    public String toString() {
        return "Name: " + name + System.lineSeparator() + "Attributes: " + 
                attributes.stream().map(a -> a.toString())
                .collect(Collectors.joining(" / "));
    }
    
}
