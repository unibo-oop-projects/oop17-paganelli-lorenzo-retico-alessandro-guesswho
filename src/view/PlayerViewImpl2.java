package view;

import javax.swing.JFrame;

import controller.Controller;
import controller.Difficulty;
import model.player.Player;

/**
 * 
 * PlayerView's implementation.
 *
 */
public class PlayerViewImpl2 extends JFrame implements PlayerView {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;

    /**
     * @param diff .
     * @param observer .
     * @param player .
     */
    public PlayerViewImpl2(final Difficulty diff, final Controller observer, final Player player) {
    }

    @Override
    public void update() {
        // TODO Auto-generated method stub
    }

    /**
     * 
     */
    @Override
    public boolean showQuestion(final String question) {
        // TODO Auto-generated method stub
        return false;
    }

    /**
     * 
     */
    @Override
    public void showMessage(final String message) {
        // TODO Auto-generated method stub
    }

    /**
     * 
     */
    @Override
    public void gameFinished(final String message) {
        // TODO Auto-generated method stub
    }

    @Override
    public void setEnabled(boolean bool) {
        // TODO Auto-generated method stub
        
    }

}
