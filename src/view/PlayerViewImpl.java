package view;

import controller.Difficulty;
import controller.GuessWho;
import model.Player;
/**
 * 
 * PlayerView's implementation.
 *
 */
public class PlayerViewImpl implements PlayerView {

    private final Difficulty difficulty;
    private final GuessWho observer;
    private final Player player;
    /**
     * PlayerViewImpl's constructor.
     * @param difficulty the game's difficulty
     * @param observer the game's observer
     * @param player the relative player
     */
    public PlayerViewImpl(final Difficulty difficulty, final GuessWho observer, final Player player) {
        this.difficulty = difficulty;
        this.observer = observer;
        this.player = player;
    }
    /**
     * {@inheritDoc}
     */
    @Override
    public void update() {
        // TODO Auto-generated method stub

    }
    /**
     * {@inheritDoc}
     */
    @Override
    public void setEnabled(final boolean bool) {
        // TODO Auto-generated method stub

    }
    /**
     * {@inheritDoc}
     */
    @Override
    public boolean showQuestion(final String question) {
        // TODO Auto-generated method stub
        return false;
    }
    /**
     * {@inheritDoc}
     */
    @Override
    public void showMessage(final String message) {
        // TODO Auto-generated method stub

    }

}
