package concurrentcontroller.command;

import concurrentcontroller.PlayerViewObserver;
import concurrentcontroller.playercontroller.PlayerController;
import utilities.Utilities;

/**
 * 
 * Exiting command.
 *
 */
public class ExitCommand implements Command {

    private final PlayerController player;
    /**
     * Exiting Commands can be created by giving a PlayerController.
     * @param player the player that execute the command
     */
    public ExitCommand(final PlayerController player) {
        Utilities.requireNonNull(player);
        this.player = player;
    }

    /**
     * @{inheritDoc}
     */
    @Override
    public void execute(final PlayerViewObserver controller) {
        controller.close(player);
    }

}
