package model.player;

import java.util.Set;
import model.character.Character;
import utilities.Utilities;
import model.AbstractBuilder;

/**
 * Implementation of PlayerBuilder.
 */
public class PlayerBuilderImpl implements PlayerBuilder {

    private final AbstractBuilder<Integer, Character, Player> builder = new AbstractBuilder<Integer, Character, Player>() {
        protected Player buildZ() {
            return new PlayerImpl(getYs(), getX());
        }
    };

    /**
     * @inheritDoc
     */
    @Override
    public PlayerBuilder setAttempts(final Integer attempts) {
        Utilities.requireNonNull(attempts);
        if (attempts < 1) {
            throw new IllegalArgumentException("At least one attempt");
        }
        builder.setX(attempts);
        return this;
    }

    /**
     * @inheritDoc
     */
    @Override
    public PlayerBuilder setCharacters(final Set<Character> characters) {
        Utilities.requireNonNull(characters);
        if (characters.size() < 2) {
            throw new IllegalArgumentException("At least two characters");
        }
        builder.addAllY(characters);
        return this;
    }

    /**
     * @inheritDoc
     */
    @Override
    public Player build() {
        return builder.build();
    }

}
