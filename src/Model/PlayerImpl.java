package Model;

import java.util.*;
import java.util.stream.Collectors;

import Utilities.Attributes;

public class PlayerImpl implements Player {

    private Character selected;
    private Set<Character> characters;
    private int remainingAttempts;
    private boolean hasSelected = false;
   
    public PlayerImpl(Set<Character> characters, int attempts) {
        if(characters.size() < 2 || attempts < 1) {
            throw new IllegalArgumentException();
        }
        this.characters = new HashSet<>(characters);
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
    public void select(String name) {
        if(hasSelected) {
            throw new IllegalStateException();
        } else if(name == null || !characters.stream().anyMatch(c -> c.getName().equals(name))) {
            throw new IllegalArgumentException();
        }
        this.selected = characters.stream().filter(c -> c.getName().equals(name)).findFirst().get();
        hasSelected = true;
    }

    @Override
    public Set<String> availableQuestions() {
        return characters.stream().flatMap(character -> character.getAttributes().stream())
                .flatMap(attribute -> attribute.toQuestions().stream())
                .distinct()
                .filter(question -> characters.stream().anyMatch(c -> !c.has(Attributes.fromQuestion(question))))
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
