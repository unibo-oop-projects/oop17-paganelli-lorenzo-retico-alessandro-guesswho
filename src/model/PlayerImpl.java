package model;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Implement class for Player.
 */
public class PlayerImpl implements Player {

    private Character selected;
    private final Set<Character> characters;
    private int remainingAttempts;
    private boolean hasSelected;

    /**
     * Allows to create a Player given a Set of Characters and a number of attempts.
     * @param characters to play with
     * @param attempts available
     */
    public PlayerImpl(final Set<Character> characters, final Integer attempts) {
        if (characters == null || attempts == null || characters.size() < 2 || attempts < 1) {
            throw new IllegalArgumentException();
        }
        this.characters = new HashSet<>(characters);
        this.remainingAttempts = attempts;
    }

    /**
     * @inheritDoc
     */
    @Override
    public Character getSelected() {
        if (!hasSelected) {
            throw new IllegalStateException();
        }
        return this.selected;
    }

    /**
     * @inheritDoc
     */
    @Override
    public Set<Character> getAvailables() {
        return Collections.unmodifiableSet(characters);
    }

    /**
     * @inheritDoc
     */
    @Override
    public int getRemainingAttempts() {
        return this.remainingAttempts;
    }

    /**
     * @inheritDoc
     */
    @Override
    public void select(final String name) {
        if (hasSelected) {
            throw new IllegalStateException();
        } else if (name == null || !characters.stream().anyMatch(c -> c.getName().equals(name))) {
            throw new IllegalArgumentException();
        }
        this.selected = characters.stream().filter(c -> c.getName().equals(name)).findFirst().get();
        hasSelected = true;
    }

    /**
     * @inheritDoc
     */
    @Override
    public Set<String> availableQuestions() {
        return characters.stream().flatMap(character -> character.getAttributes().stream())
                .flatMap(attribute -> attribute.toQuestions().stream())
                .distinct()
                .filter(question -> characters.stream().anyMatch(c -> !c.has(Attributes.fromQuestion(question))))
                .collect(Collectors.toSet());
    }

    /**
     * @inheritDoc
     */
    @Override
    public void decreaseAttempts() {
        this.remainingAttempts--;
    }

    /**
     * @inheritDoc
     */
    @Override
    public void filter(final Attribute attribute, final boolean b) {
        characters.removeIf(character -> b ? !character.has(attribute) : character.has(attribute));
    }

    /**
     * @inheritDoc
     */
    @Override
    public void remove(final String name) {
        characters.removeIf(character -> character.getName().equals(name));
    }

    /***/
    @Override
    public String toString() {
        return "player";
    }

}
