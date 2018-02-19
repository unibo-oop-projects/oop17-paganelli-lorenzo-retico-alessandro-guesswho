package Utilities;

import Model.Attribute;
import Model.Character;

public interface CharacterBuilder {
    
    void setName(String name);

    void add(Attribute attribute);
    
    Character build();
    
}
