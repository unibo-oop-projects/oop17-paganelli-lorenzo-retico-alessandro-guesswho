package model;

import java.util.Collections;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import Controller.Action;
import Controller.Pair;

/**
 */
public final class Ai {

    /**
     * 
     */
    public enum Difficulty {
        /**
         * 
         */
        EASY(p -> p.getAvailables().size() > 3, p -> p.getAvailables().iterator().next().getName(),
                p -> p.availableQuestions().iterator().next()),
        /**
         * 
         */
        HARD(p -> p.getAvailables().size() > 1, p -> Ai.findBestQuestion(p),
                p -> p.availableQuestions().iterator().next());

        private final Predicate<Player> condition;
        private final Function<Player, String> guess;
        private final Function<Player, String> ask;

        Difficulty(final Predicate<Player> condition, final Function<Player, String> guess, 
                final Function<Player, String> ask) {
            this.condition = condition;
            this.guess = guess;
            this.ask = ask;
        }

        /**
         * @return .
         */
        public Function<Player, String> guess() {
            return guess;
        }
        /**
         * @return .
         */
        public Function<Player, String> ask() {
            return ask;
        }
        /**
         * @return .
         */
        public Predicate<Player> condition() {
            return condition;
        }
    }

    private static Difficulty difficulty = Difficulty.EASY;

    private Ai() {
    }

    /**
     * @param difficulty .
     */
    public static void setDifficulty(final Difficulty difficulty) {
        if (difficulty == null) {
            throw new IllegalArgumentException();
        }
        Ai.difficulty = difficulty;
    }

    /**
     * @param player .
     * @return .
     */
    public static Pair<Action, String> play(final Player player) {
        if (player == null) {
            throw new IllegalArgumentException();
        }
        return difficulty.condition().test(player) 
                ? new Pair<>(Action.ASK, difficulty.ask().apply(player))
                : new Pair<>(Action.GUESS, difficulty.guess().apply(player));
    }

    private static String findBestQuestion(final Player player) {
        final Set<String> questions = player.getAvailables().stream()
                .flatMap(character -> character.getAttributes().stream())
                .flatMap(attribute -> attribute.toQuestions().stream())
                .collect(Collectors.toSet());
        return questions.stream().max((s1, s2) -> Integer.compare(Collections.frequency(questions, s1),
                Collections.frequency(questions, s2))).get();
    }

}
