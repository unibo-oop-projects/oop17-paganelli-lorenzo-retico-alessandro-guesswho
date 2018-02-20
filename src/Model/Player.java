package Model;

import java.util.*;

public interface Player {
    
    Character getSelected();
    
    Set<Character> getAvailables();
    
    int getRemainingAttempts();
    
    void select(Character selected);
    
    Set<String> availableQuestions();
    
    void decreaseAttempts();
    
    void filter(Attribute attribute, boolean b);

    void remove(String name);
    
}
