package concurrentcontroller.command;

import concurrentcontroller.PlayerViewObserver;
import concurrentcontroller.playercontroller.PlayerController;
import utilities.Utilities;
/**
 * 
 * Selecting command.
 *
 */
public class SelectCommand implements Command {

    private final String character;
    private final PlayerController player;
    /**
     * Selecting Commands can be created by giving a String and a PlayerController.
     * @param character the character selected
     * @param player the player that execute the command
     */
    public SelectCommand(final String character, final PlayerController player) {
        Utilities.requireNonNull(character, player);
        this.character = character;
        this.player = player;
    }

    /**
     * @{inheritDoc}
     */
    @Override
    public void execute(final PlayerViewObserver controller) {
       controller.select(player, character);
    }

}
