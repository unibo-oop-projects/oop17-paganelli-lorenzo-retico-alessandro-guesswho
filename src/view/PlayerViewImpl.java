package view;

import java.awt.*;
import java.util.*;
import java.util.stream.Collectors;
import java.util.List;
import javax.swing.*;
import controller.Difficulty;
import model.player.Player;
import model.question.Question;
import controller.PlayerViewObserver;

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
    private final PlayerViewObserver observer;
    private final Player player;
    private Set<JButton> characters;
    private Set<QuestionButton> questions;
    private boolean hasSelected;
    /**
     * PlayerViewImpl's constructor.
     * @param difficulty the game's difficulty
     * @param observer the game's observer
     * @param player the relative player
     */
    public PlayerViewImpl(final Difficulty difficulty, final PlayerViewObserver observer, final Player player) {
        super();
        final JPanel south = new JPanel(new FlowLayout());
        final JPanel center = new JPanel(new FlowLayout());
        this.difficulty = difficulty;
        this.observer = observer;
        this.player = player;
        characters = player.getAvailables().stream().map(c -> new JButton(c.getName())).collect(Collectors.toSet());
        characters.forEach(b -> b.addActionListener(e -> {
            if (hasSelected) {
                setEnabled(false);
                observer.guessCharacter(b.getText());
            } else {
                characterSelected(b.getText());
            }
        }));
        questions = player.availableQuestions().stream().map(q -> new QuestionButton(q)).collect(Collectors.toSet());
        questions.forEach(b -> b.addActionListener(e -> observer.askOpponent(b.getQuestion())));
        questions = player.availableQuestions().stream().map(q -> new QuestionButton(q)).collect(Collectors.toSet());
        questions.forEach(b -> b.addActionListener(e -> {
            setEnabled(false);
            observer.askOpponent(b.getQuestion());
        }));
        questions.forEach(q -> q.setEnabled(false));
        characters.forEach(c -> center.add(c));
        questions.forEach(q -> south.add(q));
        this.getContentPane().add(BorderLayout.SOUTH, south);
        this.getContentPane().add(BorderLayout.CENTER, center);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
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
            final List<Question> remainingQuestions = player.availableQuestions().stream().collect(Collectors.toList());
            questions = questions.stream().filter(b -> remainingQuestions.contains(b.getQuestion())).collect(Collectors.toSet());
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
        observer.select(player, name);
    }
    /**
     * {@inheritDoc}
     */
    @Override
    public void gameFinished(final String message) {
        JOptionPane.showMessageDialog(this, message, "Game is finished", JOptionPane.CLOSED_OPTION);
        this.setVisible(false);
    }

    static class QuestionButton extends JButton {

        /***/
        private static final long serialVersionUID = 1L;

        private final Question question;

        QuestionButton(final Question question) {
            super(question.toString());
            this.question = question;
        }

        public Question getQuestion() {
            return question;
        }

    }

}
