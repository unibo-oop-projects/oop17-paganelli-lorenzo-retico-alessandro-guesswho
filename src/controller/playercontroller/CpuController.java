package controller.playercontroller;

import controller.*;
import model.ai.*;
import model.player.*;
import utilities.*;

/**
 * 
 */
public class CpuController extends AbstractPlayerController implements PlayerController {

    private final Ability cpuAbility;

    /**
     * @param difficulty .
     */
    public CpuController(final Difficulty difficulty) {
        super(new PlayerBuilderImpl().setAttempts(difficulty.getAttempts()).setCharacters(Resources.demoPack()).build());
        this.cpuAbility = difficulty.getCpuAbility();
        super.getPlayer().select(Utilities.getRandom(getPlayer().getAvailables()).getName());
    }

    /**
     * @inheritDoc
     */
    @Override
    public void play(final PlayerViewObserver controller) {
        Utilities.requireNonNull(controller);
        new Ai(cpuAbility).apply(getPlayer()).execute(controller);
    }

}
