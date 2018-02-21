package view;

import controller.GuessWhoViewObserver;
import controller.Mode;

/**
 * 
 * GuessWhoView implementation.
 *
 */
public class GuessWhoViewImpl implements GuessWhoView {

    private final Mode mode;
    private final GuessWhoViewObserver observer;

    /**
     * GuessWhoViewImpl's constructor.
     * @param mode the game's mode
     * @param observer the game's controller
     */
    public GuessWhoViewImpl(final Mode mode, final GuessWhoViewObserver observer) {
        this.mode = mode;
        this.observer = observer;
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
