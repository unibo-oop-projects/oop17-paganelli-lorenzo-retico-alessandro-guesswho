package model;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import utilities.Utilities;

/**
 * Implementation of Character Builder.
 */
public class CharacterBuilderImpl implements CharacterBuilder {

    private String name;
    private final Set<Attribute> attributes = new HashSet<>();
    private boolean hasBuilt;

    /**
     * @inheritDoc
     */
    @Override
    public CharacterBuilder setName(final String name) {
        Utilities.requireNonNull(name);
        this.check();
        this.name = name;
        return this;
    }

    /**
     * @inheritDoc
     */
    @Override
    public CharacterBuilder add(final Attribute attribute) {
        Utilities.requireNonNull(attribute);
        if (attributes.stream().anyMatch(attr -> attr.getTrait().equals(attribute.getTrait()))) {
            throw new IllegalArgumentException("Trait already described: " + attribute.getTrait());
        }
        this.check();
        attributes.add(attribute);
        return this;
    }

    /**
     * @inheritDoc
     */
    @Override
    public CharacterBuilder addAll(final Attribute...attributes) {
        Arrays.stream(attributes).forEach(this::add);
        return this;
    }

    /**
     * @inheritDoc
     */
    @Override
    public Character build() {
        this.check();
        if (name == null || attributes.isEmpty()) {
            throw new IllegalStateException("Name or attributes have not been set");
        }
        hasBuilt = true;
        return new CharacterImpl(name, attributes);
    }

    private void check() {
        if (hasBuilt) {
            throw new IllegalStateException("Has already been built");
        }
    }

}
