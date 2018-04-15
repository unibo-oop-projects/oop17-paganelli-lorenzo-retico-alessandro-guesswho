package model.ai;

import java.util.function.*;
import java.util.stream.Collectors;
import model.player.Player;
import model.character.Character;
import model.question.Question;
import utilities.Utilities;
import model.attribute.feature.Trait;

/**
 * Enumeration representing different levels of ability.
 * Each ability has a guessing condition, a guessing function and an asking function, the more
 * the ability level is high the more this functions are tricky.
 */
public enum Ability {
    /***/
    BEGINNER(p -> p.getRemaining().size() < 4, p -> Utilities.getRandom(p.getRemaining()), Ability::randomNonGuessingQ),
    /***/
    ADVANCED(p -> p.getRemaining().size() < 2, BEGINNER.guessingFunction, new MedianQuestion());

    private final Predicate<Player> guessingCondition;
    private final Function<Player, Character> guessingFunction;
    private final Function<Player, Question> askingFunction;

    Ability(final Predicate<Player> guessingCondition, final Function<Player, Character> guessingFunction,
            final Function<Player, Question> askingFunction) {
        this.guessingCondition = guessingCondition;
        this.guessingFunction = guessingFunction;
        this.askingFunction = askingFunction;
    }

    Predicate<Player> guessingCondition() {
        return guessingCondition;
    }

    Function<Player, Question> askingFunction() {
        return askingFunction;
    }

    Function<Player, Character> guessingFunction() {
        return guessingFunction;
    }

    private static Question randomNonGuessingQ(final Player p) {
        return Utilities.getRandom(p.availableQuestions().stream()
                .filter(q -> !q.toAttribute().getTrait().equals(Trait.NAME)).collect(Collectors.toList()));
    }

}
