package model;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import utilities.Utilities;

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
     * @throws IllegalArgumentException 
     *                  in case of null argument or
     *                  in case the characters are less than the minimum to play, i.e. 2 or
     *                  in case the attempts are less than the minimum to play, i.e. 1
     * @param characters to play with
     * @param attempts available
     */
    public PlayerImpl(final Set<Character> characters, final Integer attempts) {
        Utilities.requireNonNull(characters, attempts);
        if (characters.size() < 2 || attempts < 1) {
            throw new IllegalArgumentException("Characters or attempts are less than the minimum to play");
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
            throw new IllegalStateException("Player has not selected yet");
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
            throw new IllegalStateException("Player has already selected");
        }
        Utilities.requireNonNull(name);
        this.checkContains(name);
        this.selected = characters.stream().filter(c -> c.getName().equals(name)).findFirst().get();
        hasSelected = true;
    }

    /**
     * @inheritDoc
     */
    @Override
    public List<String> availableQuestions() {
        return characters.stream().flatMap(character -> character.getAttributes().stream())
                .flatMap(attribute -> attribute.toQuestions().stream())
                .filter(question -> characters.stream().anyMatch(c -> !c.has(Attributes.fromQuestion(question))))
                .collect(Collectors.toList());
    }

    /**
     * @inheritDoc
     */
    @Override
    public void decreaseAttempts() {
        if (remainingAttempts == 0) {
            throw new IllegalStateException("No remaining attempts");
        }
        this.remainingAttempts--;
    }

    /**
     * @inheritDoc
     */
    @Override
    public void filter(final Attribute attribute, final Boolean b) {
        Utilities.requireNonNull(attribute, b);
        characters.removeIf(character -> b ? !character.has(attribute) : character.has(attribute));
    }

    /**
     * @inheritDoc
     */
    @Override
    public void remove(final String name) {
        Utilities.requireNonNull(name);
        this.checkContains(name);
        characters.removeIf(character -> character.getName().equals(name));
    }

    /***/
    @Override
    public String toString() {
        return "player";
    }

    private void checkContains(final String name) {
        if (!characters.stream().anyMatch(character -> character.getName().equals(name))) {
            throw new IllegalArgumentException("The name does not match any character: " + name);
        }
    }

}
