package Model;

import java.util.*;
import java.util.stream.Collectors;

public class PlayerImpl implements Player {

    private Character selected;
    private Set<Character> characters;
    private int remainingAttempts;
    private boolean hasSelected = false;
   
    public PlayerImpl(Set<Character> characters, int attempts) {
        if(characters.size() < 2 || attempts < 1) {
            throw new IllegalArgumentException();
        }
        this.characters = characters;
        this.remainingAttempts = attempts;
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
    public int getRemainingAttempts() {
        return this.remainingAttempts;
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
    public Set<String> availableQuestions() {
        return characters.stream().flatMap(character -> character.getAttributes().stream())
                .flatMap(attribute -> attribute.toQuestions().stream())
                .distinct()
                .collect(Collectors.toSet());
    }
    
    @Override
    public void decreaseAttempts() {
        this.remainingAttempts--;
    }
    
    @Override
    public void filter(Attribute attribute, boolean b) {
        characters.removeIf(character -> b ? !character.has(attribute) : character.has(attribute));
    }

    @Override
    public void remove(String name) {
        characters.removeIf(character -> character.getName().equals(name));
    }

}
