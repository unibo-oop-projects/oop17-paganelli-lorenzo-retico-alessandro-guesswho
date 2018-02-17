package Model;

import java.util.*;
import java.util.stream.Collectors;


public abstract class AbstractPlayer implements Player {
    
    private final static int MINIMUM_CHARACTERS = 1;
    
    private Character selected;
    private Set<Character> characters;
    private boolean hasSelected = false;
   
    public AbstractPlayer(Set<Character> characters) {
        if(characters.size() < MINIMUM_CHARACTERS) {
            throw new IllegalArgumentException();
        }
        this.characters = characters;
    }
    
    @Override
    public void select(Character character) {
        if(hasSelected) {
            throw new IllegalStateException();
        }
        this.selected = Objects.requireNonNull(character);
        hasSelected = true;
    }
    
    @Override
    public Character getSelected() {
        if(!hasSelected) {
            throw new IllegalStateException();
        }
        return this.selected;
    }

    @Override
    public Set<Character> getAvailables() {
        return Collections.unmodifiableSet(characters);
    }
    
    @Override
    public Set<String> availableQuestions() {
        return characters.stream().flatMap(character -> character.getAttributes().stream())
                .flatMap(attribute -> attribute.toQuestions().stream())
                .distinct()
                .collect(Collectors.toSet());
    }

    @Override
    public abstract void startTurn();

    @Override
    public abstract boolean answerTo(Attribute attribute);

    @Override
    public void answerReceived(boolean bool, Attribute attribute) {
        characters.removeIf(character -> bool ? !character.has(attribute) : character.has(attribute));
    }

    @Override
    public boolean guessCharacter(Character character) {
        return selected.equals(character);
    }
}
