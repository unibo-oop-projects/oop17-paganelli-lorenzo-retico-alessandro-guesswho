package Utilities;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import Model.Attribute;
import Model.Character;
import Model.CharacterImpl;

public class CharacterBuilderImpl implements CharacterBuilder {
    
    private String name;
    private Set<Attribute> attributes = new HashSet<>();
    private boolean hasBuilt = false;

    @Override
    public void setName(String name) {
        this.check();
        this.name = Objects.requireNonNull(name);
    }
    
    @Override
    public void add(Attribute attribute) {
        this.check();
        if(attributes.stream().anyMatch(attr -> attr.getTrait().equals(attribute.getTrait()))) {
            throw new IllegalArgumentException("This character already has "+attribute.getTrait());
        }
        attributes.add(Objects.requireNonNull(attribute));
    }

    @Override
    public Character build() {
        this.check();
        if(name == null || attributes == null) {
            throw new IllegalStateException();
        }
        hasBuilt = true;
        return new CharacterImpl(name, attributes);
    }
    
    private void check() {
        if(hasBuilt) {
            throw new IllegalStateException();
        }
    }

}
