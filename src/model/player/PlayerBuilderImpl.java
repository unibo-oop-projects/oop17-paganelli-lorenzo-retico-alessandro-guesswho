package model.player;

import java.util.Set;
import model.character.Character;
import utilities.Utilities;
import model.AbstractBuilder;

/**
 * Implementation of PlayerBuilder.
 */
public class PlayerBuilderImpl extends AbstractBuilder<Integer, Character, Player> implements PlayerBuilder {

    /**
     * @inheritDoc
     */
    @Override
    public PlayerBuilder setAttempts(final Integer attempts) {
        Utilities.requireNonNull(attempts);
        if (attempts < 1) {
            throw new IllegalArgumentException("At least one attempt");
        }
        super.setX(attempts);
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
        super.addAllY(characters);
        return this;
    }

    /**
     * @inheritDoc
     */
    @Override
    public Player build() {
        return super.build();
    }

    @Override
    protected Player buildZ() {
        return new PlayerImpl(super.getYs(), super.getX());
    }

}
