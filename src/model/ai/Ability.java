package model.ai;

import java.util.Collections;
import java.util.function.*;
import model.player.Player;
import model.question.Question;
import utilities.Utilities;
import model.character.Character;

/**
 * Enumeration representing different levels of ability.
 * Each ability has a guessing condition, a guessing function and an asking function, the more
 * the ability level is high the more this functions are tricky.
 */
public enum Ability {
    /***/
    BEGINNER(p -> p.getAvailables().size() < 4, p -> Utilities.getRandom(p.getAvailables()), 
            p -> Utilities.getRandom(p.availableQuestions())),
    /***/
    ADVANCED(p -> p.getAvailables().size() < 2, p -> Utilities.getRandom(p.getAvailables()), 
            p -> findBestQuestion(p));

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

    /*
     * Given a Player allows to get the best question to ask.
     * i.e. the one that allows to delete the highest number of Characters
     */
    private static Question findBestQuestion(final Player player) {
        return player.availableQuestions().stream().max((q1, q2) -> Integer.compare(
                Collections.frequency(player.availableQuestions(), q1), 
                Collections.frequency(player.availableQuestions(), q2)))
                .orElseThrow(() -> new IllegalStateException("No questions available for this player")); 
    }

}
