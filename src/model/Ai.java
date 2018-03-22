package model;

import java.util.Collections;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import controller.GuessWhoController;
import utilities.Messages;
import utilities.Utilities;

/**
 * Utility class that simulates Players' decisions.
 */
public final class Ai {

    /**
     * Enum representing different levels of ability.
     * Each ability has a guessing condition, a guessing function and an asking function, the more
     * the ability level is high the more this functions are tricky
     */
    public enum Ability {
        /***/
        BEGINNER(p -> p.getAvailables().size() < 4, p -> Utilities.getRandom(p.getAvailables()), 
                p -> Utilities.getRandom(p.availableQuestions())),
        /***/
        ADVANCED(p -> p.getAvailables().size() < 3, p -> Utilities.getRandom(p.getAvailables()), 
                p -> findBestQuestion(p));

        private final Predicate<Player> guessingCondition;
        private final Function<Player, Character> guessingFunction;
        private final Function<Player, String> askingFunction;

        Ability(final Predicate<Player> guessingCondition, final Function<Player, Character> guessingFunction,
                final Function<Player, String> askingFunction) {
            this.guessingCondition = guessingCondition;
            this.guessingFunction = guessingFunction;
            this.askingFunction = askingFunction;
        }

        Predicate<Player> guessingCondition() {
            return guessingCondition;
        }

        Function<Player, String> askingFunction() {
            return askingFunction;
        }

        Function<Player, Character> guessingFunction() {
            return guessingFunction;
        }
    }

    private static Ability ability = Ability.BEGINNER;

    private Ai() {
    }

    /**
     * Allows to set Ability for the next decisions.
     * @throws IllegalArgumentException 
     *              in case of null argument
     * @param ability
     *              the new ability level
     */
    public static void setAbility(final Ability ability) {
        Utilities.requireNonNull(ability);
        Ai.ability = ability;
    }

    /**
     * Allows to get a new move, given a Player.
     * The decision is taken by jointly applying guessing condition, guessing function and asking function 
     * from the current ability level to the Player.
     * @throws IllegalArgumentException 
     *              in case of null argument
     * @param p
     *              the Player that Ai replaces
     * @return Consumer<GuessWhoController>
     *              a new move in form of Consumer<GuessWhoController>
     */
    public static Consumer<GuessWhoController> nextMove(final Player p) {
        Utilities.requireNonNull(p);
        return ability.guessingCondition().test(p) 
                ? controller -> controller.askOpponent(Messages.CHARACTER_QUESTION + ability.guessingFunction().apply(p).getName() + Messages.QUESTION_SUFFIX) 
                : controller -> controller.askOpponent(ability.askingFunction().apply(p));
    }

    /*
     * Given a Player allows to get the best question to ask.
     * i.e. the one that allows to delete the highest number of Characters
     */
    private static String findBestQuestion(final Player player) {
        return player.availableQuestions().stream().max((q1, q2) -> Integer.compare(
                Collections.frequency(player.availableQuestions(), q1), 
                Collections.frequency(player.availableQuestions(), q2)))
                .orElseThrow(() -> new IllegalStateException("No questions available for this player")); 
    }

}
