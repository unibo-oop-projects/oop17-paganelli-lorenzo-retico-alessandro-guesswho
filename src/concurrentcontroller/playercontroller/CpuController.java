package concurrentcontroller.playercontroller;

import concurrentcontroller.*;
import model.ai.*;
import model.player.*;
import utilities.*;
import utilities.resources.Resources;

/**
 * 
 */
public class CpuController extends AbstractPlayerController implements PlayerController {

    private final Ability cpuAbility;

    /**
     * @param difficulty .
     * @param controller .
     */
    public CpuController(final Difficulty difficulty, final PlayerViewObserver controller) {
        super(new PlayerBuilderImpl().setAttempts(difficulty.getAttempts()).setCharacters(Resources.getCharacters()).build(), controller);
        this.cpuAbility = difficulty.getCpuAbility();
        super.getPlayer().select(Utilities.getRandom(getPlayer().getAvailables()).getName());
    }

    /**
     * @inheritDoc
     */
    @Override
    public void play() {
        System.out.println(cpuAbility);
        //new Ai(cpuAbility).apply(getPlayer()).execute(getController());
    }

}
