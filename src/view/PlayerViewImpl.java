package view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import controller.Difficulty;
import controller.GuessWho;
import model.player.Player;
/**
 * 
 * PlayerView's implementation.
 *
 */
public class PlayerViewImpl extends JFrame implements PlayerView {

    /**
     * 
     */
    private static final long serialVersionUID = 3357417883056518740L;
    private final Difficulty difficulty;
    private final GuessWho observer;
    private final Player player;
    private Set<JButton> characters;
    private Set<JButton> questions;
    private boolean hasSelected;
    /**
     * PlayerViewImpl's constructor.
     * @param difficulty the game's difficulty
     * @param observer the game's observer
     * @param player the relative player
     */
    public PlayerViewImpl(final Difficulty difficulty, final GuessWho observer, final Player player) {
        final JPanel south = new JPanel(new FlowLayout());
        final JPanel center = new JPanel(new FlowLayout());
        this.difficulty = difficulty;
        this.observer = observer;
        this.player = player;
        characters = player.getAvailables().stream().map(c -> new JButton(c.getName())).collect(Collectors.toSet());
        characters.forEach(b -> b.addActionListener(e -> {
            if (hasSelected) {
                observer.tryToGuess(b.getText());
            } else {
                characterSelected(b.getText());
            }
        }));
        questions = player.availableQuestions().stream().map(q -> new JButton(q.toString())).collect(Collectors.toSet());
        questions.forEach(b -> b.addActionListener(e -> observer.askOpponent(b.getText())));
        questions.forEach(q -> q.setEnabled(false));
        characters.forEach(c -> center.add(c));
        questions.forEach(q -> south.add(q));
        this.getContentPane().add(BorderLayout.SOUTH, south);
        this.getContentPane().add(BorderLayout.CENTER, center);
        this.dispose();
        this.pack();
        this.setVisible(true);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void update() {
        if (difficulty == Difficulty.NORMAL) {
            final List<String> remainingQuestions = player.availableQuestions().stream().map(q -> q.toString()).collect(Collectors.toList());
            questions = questions.stream().filter(b -> remainingQuestions.contains(b.getText())).collect(Collectors.toSet());
        }
        final Set<String> remainingCharacters = player.getAvailables().stream().map(c -> c.getName()).collect(Collectors.toSet());
        characters = characters.stream().filter(b -> remainingCharacters.contains(b.getText())).collect(Collectors.toSet());
    }
    /**
     * {@inheritDoc}
     */
    @Override
    public void setEnabled(final boolean bool) {
        characters.forEach(c -> c.setEnabled(bool));
        questions.forEach(c -> c.setEnabled(bool));
    }
    /**
     * {@inheritDoc}
     */
    @Override
    public boolean showQuestion(final String question) {
       final int answer = JOptionPane.showConfirmDialog(this, question, "Opponent ask you...", JOptionPane.YES_NO_OPTION);
       return answer == 1 ? false : true;
    }
    /**
     * {@inheritDoc}
     */
    @Override
    public void showMessage(final String message) {
        JOptionPane.showMessageDialog(this, message, "Message", JOptionPane.OK_OPTION);
    }

    private void characterSelected(final String name) {
        characters.forEach(b -> b.setEnabled(false));
        hasSelected = true;
        player.select(name);
        observer.hasSelected(name, player);
    }
    /**
     * {@inheritDoc}
     */
    @Override
    public void gameFinished(final String message) {
        JOptionPane.showMessageDialog(this, message, "Game is finished", JOptionPane.CLOSED_OPTION);
        this.setVisible(false);
    }
}
