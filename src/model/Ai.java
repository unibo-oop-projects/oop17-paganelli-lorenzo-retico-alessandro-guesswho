package model;

import java.util.Collections;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import controller.Action;
import utilities.Pair;

/**
 */
public final class Ai {

    /**
     * 
     */
    public enum CpuAbility {
        /**
         * 
         */
        BEGINNER(p -> p.getAvailables().size() > 3, p -> p.availableQuestions().iterator().next(), 
                p -> p.getAvailables().iterator().next().getName()),
        /**
         * 
         */
        ADVANCED(p -> p.getAvailables().size() > 1, p -> Ai.findBestQuestion(p), 
                BEGINNER.guessFunction());

        private final Predicate<Player> condition;
        private final Function<Player, String> askFunction;
        private final Function<Player, String> guessFunction;

        CpuAbility(final Predicate<Player> condition, final Function<Player, String> askFunction, 
                final Function<Player, String> guessFunction) {
            this.condition = condition;
            this.askFunction = askFunction;
            this.guessFunction = guessFunction;
        }

        /**
         * @return .
         */
        public Predicate<Player> condition() {
            return condition;
        }
        /**
         * @return .
         */
        public Function<Player, String> askFunction() {
            return askFunction;
        }
        /**
         * @return .
         */
        public Function<Player, String> guessFunction() {
            return guessFunction;
        }

    }

    private static CpuAbility ability = CpuAbility.BEGINNER;

    private Ai() {
    }

    /**
     * @param newAbility .
     */
    public static void setAbility(final CpuAbility newAbility) {
        if (newAbility == null) {
            throw new IllegalArgumentException();
        }
        ability = newAbility;
    }

    /**
     * @param player .
     * @return .
     */
    public static Pair<Action, String> play(final Player player) {
        if (player == null) {
            throw new IllegalArgumentException();
        }
        return ability.condition().test(player) 
                ? new Pair<>(Action.ASK, ability.askFunction().apply(player))
                : new Pair<>(Action.GUESS, ability.guessFunction().apply(player));
    }

    private static String findBestQuestion(final Player player) {
        final Set<String> questions = player.getAvailables().stream()
                .flatMap(character -> character.getAttributes().stream())
                .flatMap(attribute -> attribute.toQuestions().stream())
                .filter(question -> player.getAvailables().stream().anyMatch(c -> !c.has(Attributes.fromQuestion(question))))
                .collect(Collectors.toSet());
        return questions.stream().max((s1, s2) -> Integer.compare(Collections.frequency(questions, s1),
                Collections.frequency(questions, s2))).get();
    }

}
