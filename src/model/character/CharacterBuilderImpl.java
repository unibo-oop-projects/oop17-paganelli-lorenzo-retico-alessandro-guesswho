package model.character;

import java.util.Collection;
import model.AbstractBuilder;
import model.attribute.Attribute;
import utilities.Utilities;

/**
 * Implementation of CharacterBuilder.
 */
public class CharacterBuilderImpl extends AbstractBuilder<String, Attribute, Character> implements CharacterBuilder {

    /**
     * @inheritDoc
     */
    @Override
    public CharacterBuilder setName(final String name) {
        Utilities.requireNonNull(name);
        if (name.isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        super.setX(name);
        return this;
    }

    /**
     * @inheritDoc
     */
    @Override
    public CharacterBuilder add(final Attribute attribute) {
        super.addY(attribute);
        return this;
    }

    /**
     * @inheritDoc
     */
    @Override
    public CharacterBuilder addAll(final Attribute... attributes) {
        super.addAllY(attributes);
        return this;
    }

    /**
     * @inheritDoc
     */
    @Override
    public CharacterBuilder addAll(final Collection<Attribute> attributes) {
        super.addAllY(attributes);
        return this;
    }

    /**
     * @inheritDoc
     */
    @Override
    public Character build() {
        return super.build();
    }

    /**
     * @inheritDoc
     */
    @Override
    public AbstractBuilder<String, Attribute, Character> addY(final Attribute attribute) {
        Utilities.requireNonNull(attribute);
        if (this.getYs().stream().anyMatch(attr -> attr.getTrait().equals(attribute.getTrait()))) {
            throw new IllegalArgumentException("Trait already described: " + attribute.getTrait());
        }
        super.addY(attribute);
        return this;
    }

    /**
     * @inheritDoc
     */
    @Override
    protected Character buildZ() {
        return new CharacterImpl(super.getX(), super.getYs());
    }

}
