package model;

import java.util.HashSet;
import java.util.Set;

/**
 * 
 */
public class CharacterBuilderImpl implements CharacterBuilder {

    private String name;
    private final Set<Attribute> attributes = new HashSet<>();
    private boolean hasBuilt;

    /**
     * @inheritDoc
     */
    @Override
    public void setName(final String name) {
        this.check();
        if (name == null) {
            throw new IllegalArgumentException();
        }
        this.name = name;
    }

    /**
     * @inheritDoc
     */
    @Override
    public void add(final Attribute attribute) {
        this.check();
        if (attribute == null || attributes.stream().anyMatch(attr -> attr.getTrait().equals(attribute.getTrait()))) {
            throw new IllegalArgumentException();
        }
        attributes.add(attribute);
    }

    /**
     * @inheritDoc
     */
    @Override
    public Character build() {
        this.check();
        if (name == null || attributes == null) {
            throw new IllegalStateException();
        }
        hasBuilt = true;
        return new CharacterImpl(name, attributes);
    }

    private void check() {
        if (hasBuilt) {
            throw new IllegalStateException();
        }
    }

}
