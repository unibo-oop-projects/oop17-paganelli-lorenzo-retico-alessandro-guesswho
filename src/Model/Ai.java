package Model;

import java.util.*;
import java.util.function.*;
import java.util.stream.Collectors;
import Controller.*;

public class Ai {

    public enum Difficulty {
        EASY (p -> p.getAvailables().size() > 3, p -> p.getAvailables().iterator().next().getName(),
                p -> p.availableQuestions().iterator().next()),
        HARD (p -> p.getAvailables().size() > 1, p -> Ai.findBestQuestion(p),
                p -> p.availableQuestions().iterator().next());

    		private Predicate<Player> condition;
    		private Function<Player, String> guess;
    		private Function<Player, String> ask;

    		Difficulty(Predicate<Player> condition, Function<Player,String> guess, Function<Player,String> ask){
    			this.condition = condition;
    			this.guess = guess;
    			this.ask = ask;
    		}

    		public Function<Player,String> guess() {
    			return guess;
    		}
    		
    		public Function<Player,String> ask() {
    			return ask;
    		}
    		
    		public Predicate<Player> condition() {
    			return condition;
    		}
    }

    private static Difficulty difficulty = Difficulty.EASY;

    public static void setDifficulty(Difficulty difficulty) {
        Ai.difficulty = Objects.requireNonNull(difficulty);
    }

    public static Pair<Action, String> play(Player player) {
        return difficulty.condition().test(player) ? 
                new Pair<>(Action.ASK, difficulty.ask().apply(player))
                : new Pair<>(Action.GUESS, difficulty.guess().apply(player));
    }

    private static String findBestQuestion(Player player) {
        Set<String> questions = player.getAvailables().stream()
                .flatMap(character -> character.getAttributes().stream())
                .flatMap(attribute -> attribute.toQuestions().stream())
                .collect(Collectors.toSet());
        return questions.stream().max((s1, s2) -> Integer.compare(Collections.frequency(questions, s1),
                Collections.frequency(questions, s2))).get();
    }

}
