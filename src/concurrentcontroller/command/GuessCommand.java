package concurrentcontroller.command;

import concurrentcontroller.PlayerViewObserver;
import utilities.Utilities;

/**
 * Guessing Command.
 */
public class GuessCommand implements Command {

    private final String character;

    /**
     * Guessing Commands can be created by giving a String.
     * @param character the String representing the name of the character to guess
     */
    public GuessCommand(final String character) {
        Utilities.requireNonNull(character);
        this.character = character;
    }

    /**
     * @inheritDoc
     */
    @Override
    public void execute(final PlayerViewObserver controller) {
        controller.guessCharacter(character);
    }

}
