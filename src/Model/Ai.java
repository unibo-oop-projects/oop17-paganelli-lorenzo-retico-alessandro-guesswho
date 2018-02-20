package Model;

import java.util.*;
import java.util.stream.Collectors;
import Controller.*;

public class Ai {
    
    public enum Difficulty {
        NORMAL, MASTER;
    }
    
    private static Difficulty difficulty = Difficulty.NORMAL;
    
    public static void setDifficulty(Difficulty difficulty) {
        Ai.difficulty = Objects.requireNonNull(difficulty);
    }
    
    public static Pair<Action, String> play(Player player) {
        if(Ai.difficulty == Difficulty.NORMAL) {
            if(player.getAvailables().size() > 3) {
                return new Pair<>(Action.ASK, player.availableQuestions().stream().findFirst().get());
            }
            return new Pair<>(Action.GUESS, player.getAvailables().stream().findFirst().get().getName());
        }
        Set<String> questions = player.getAvailables().stream()
                .flatMap(character -> character.getAttributes().stream())
                .flatMap(attribute -> attribute.toQuestions().stream())
                .collect(Collectors.toSet());
        return new Pair<>(Action.ASK, questions.stream()
                .max((s1, s2) -> Integer.compare(Collections.frequency(questions, s1), Collections.frequency(questions, s2)))); 
    }

}
