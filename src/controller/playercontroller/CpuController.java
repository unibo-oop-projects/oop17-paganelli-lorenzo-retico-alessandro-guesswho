package controller.playercontroller;

import model.character.Character;

import java.util.Optional;

import controller.Controller;
import controller.Difficulty;
import model.ai.*;
import model.player.PlayerBuilderImpl;
import utilities.*;
import utilities.resources.Resources;

/***/
public class CpuController extends AbstractController implements PlayerController {

    private final Ability cpuAbility;
    private final Controller controller;

    /**
     * @param difficulty .
     * @param controller .
     */
    public CpuController(final Difficulty difficulty, final Controller controller) {
        super(new PlayerBuilderImpl().setAttempts(difficulty.getAttempts()).setCharacters(Resources.getCharacters()).build());
        Utilities.requireNonNull(controller);
        this.cpuAbility = difficulty.getCpuAbility();
        this.controller = controller;
        getPlayer().select(Utilities.getRandom(getPlayer().getAvailables()).getName());
        controller.selected(this, getPlayer().getSelected().getName());
    }

    /**
     * @inheritDoc
     */
    @Override
    public void play() {
        new Ai(cpuAbility).apply(getPlayer()).execute(controller);
    }

    @Override
    public void endGame(final Status status, final Optional<Character> opponentCharacter) {
    }

}
