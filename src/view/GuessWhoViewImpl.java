package view;

import controller.GuessWhoViewObserver;
import controller.Stage;

/**
 * 
 * GuessWhoView implementation.
 *
 */
public class GuessWhoViewImpl implements GuessWhoView {

    private final Stage stage;
    private final GuessWhoViewObserver observer;

    /**
     * GuessWhoViewImpl's constructor.
     * @param stage the game's stage
     * @param observer the game's controller
     */
    public GuessWhoViewImpl(final Stage stage, final GuessWhoViewObserver observer) {
        this.stage = stage;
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
