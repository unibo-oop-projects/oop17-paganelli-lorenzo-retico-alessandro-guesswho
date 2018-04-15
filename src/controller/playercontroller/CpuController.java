package controller.playercontroller;

import model.character.Character;
import java.util.Optional;
import controller.gamecontroller.Controller;
import controller.gameoptions.Difficulty;
import controller.resources.Resources;
import model.ai.*;
import model.player.PlayerBuilder;
import utilities.*;

/**
 * Implementation of a Cpu Player Controller.
 */
public class CpuController extends AbstractController implements PlayerController {

    private final Ai ai;
    private final Controller controller;

    /**
     * Constructor.
     * @param difficulty 
     *              the game's difficulty.
     * @param controller 
     *              the main Controller of the game.
     */
    public CpuController(final Difficulty difficulty, final Controller controller) {
        super(new PlayerBuilder().setAttempts(difficulty.getAttempts()).setCharacters(Resources.getCharacters()).build());
        Utilities.requireNonNull(controller);
        this.ai = new Ai(difficulty.getCpuAbility());
        this.controller = controller;
        getPlayer().select(Utilities.getRandom(getPlayer().getRemaining()).getName());
        controller.selected(this, getPlayer().getSelected().getName());
    }

    /**
     * @inheritDoc
     */
    @Override
    public void play() {
        controller.askOpponent(ai.apply(getPlayer()));
    }

    /**
     * @inheritDoc
     */
    @Override
    public void endGame(final Status status, final Optional<Character> opponentCharacter) {
        controller.quit(this);
    }

}
