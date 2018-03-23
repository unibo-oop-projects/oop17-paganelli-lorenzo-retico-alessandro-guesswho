package model.character;

import model.AbstractBuilder;
import model.attribute.Attribute;
import utilities.Utilities;

/**
 * Implementation of CharacterBuilder.
 */
public class CharacterBuilderImpl implements CharacterBuilder {

    private final AbstractBuilder<String, Attribute, Character> builder = new AbstractBuilder<String, Attribute, Character>() {
        protected Character buildZ() {
            return new CharacterImpl(getX(), getYs());
        }
    };

    /**
     * @inheritDoc
     */
    @Override
    public CharacterBuilder setName(final String name) {
        builder.setX(name);
        return this;
    }

    /**
     * @inheritDoc
     */
    @Override
    public CharacterBuilder add(final Attribute attribute) {
        Utilities.requireNonNull(attribute);
        if (builder.getYs().stream().anyMatch(attr -> attr.getTrait().equals(attribute.getTrait()))) {
            throw new IllegalArgumentException("Trait already described: " + attribute.getTrait());
        }
        builder.addY(attribute);
        return this;
    }

    /**
     * @inheritDoc
     */
    @Override
    public CharacterBuilder addAll(final Attribute... attributes) {
        builder.addAllY(attributes);
        return this;
    }

    /**
     * @inheritDoc
     */
    @Override
    public Character build() {
        return builder.build();
    }

}
