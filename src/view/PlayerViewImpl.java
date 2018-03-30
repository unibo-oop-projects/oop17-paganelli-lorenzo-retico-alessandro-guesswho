package view;

import java.awt.*;
import java.awt.event.*;
import java.util.Set;
import java.util.stream.Collectors;
import javax.swing.*;
import controller.*;
import model.character.Character;
import model.question.Question;

/***/
public class PlayerViewImpl extends JFrame implements PlayerView {

    /***/
    private static final long serialVersionUID = 1L;

    private final Set<JButton> characterButtons;
    private final JComboBox<Question> questions;
    private final JButton jAsk = new JButton("ask");
    private final ActionListener characterSelector;
    private final ActionListener characterGuesser;

    /**
     * @param observer .
     * @param startingQuestions .
     * @param startingCharacters .
     */
    public PlayerViewImpl(final PlayerViewObserver observer, final Set<Question> startingQuestions, final Set<Character> startingCharacters) {
        super();
        final JPanel north = new JPanel(new FlowLayout());
        final JPanel center = new JPanel(new FlowLayout());
        final JPanel south = new JPanel(new FlowLayout());
        final JLabel selected = new JLabel("Please select your character");
        questions = new JComboBox<>(startingQuestions.toArray(new Question[startingQuestions.size()]));
        characterSelector = e -> { 
            this.setEnabled(false);
            selected.setText("Selected: " + ((JButton) e.getSource()).getText());
            observer.select(((JButton) e.getSource()).getText()); 
            this.changeActionListener(); 
        };
        characterGuesser = e -> observer.guessOpponentCharacter(((JButton) e.getSource()).getText());
        final ActionListener questionAsker = e -> observer.askOpponent(questions.getItemAt(questions.getSelectedIndex()));
        characterButtons = startingCharacters.stream().map(c -> new JButton(c.getName()))
                .peek(cb -> { 
                    cb.addActionListener(characterSelector); 
                    cb.setEnabled(true); 
                })
                .peek(center::add)
                .collect(Collectors.toSet());
        jAsk.addActionListener(questionAsker);
        jAsk.setEnabled(false);
        south.add(questions);
        south.add(jAsk);
        north.add(selected);
        this.getContentPane().add(BorderLayout.NORTH, north);
        this.getContentPane().add(BorderLayout.CENTER, center);
        this.getContentPane().add(BorderLayout.SOUTH, south);
        this.pack();
        this.setVisible(true);
        this.setDefaultCloseOperation(HIDE_ON_CLOSE);
        this.addWindowListener(new WindowAdapter() {
            public void windowClosing(final WindowEvent e) throws RuntimeException {
                dispose();
                observer.quit();
            }
        });
    }

    /**
     * @inheritDoc
     */
    @Override
    public void updateCharacters(final Set<Character> remaining) {
        characterButtons.removeIf(cb -> !remaining.stream().map(c -> c.getName()).anyMatch(c -> c.equals(cb.getText())));
    }

    /**
     * @inheritDoc
     */
    @Override
    public void updateQuestions(final Set<Question> remaining) {
        questions.removeAllItems();
        remaining.forEach(q -> questions.addItem(q));
        if (remaining.isEmpty()) {
            jAsk.setVisible(false);
        }
    }

    /**
     * @inheritDoc
     */
    @Override
    public void setEnabled(final boolean bool) {
        characterButtons.forEach(c -> c.setEnabled(bool));
        jAsk.setEnabled(bool);
    }

    /**
     * @inheritDoc
     */
    @Override
    public boolean showQuestion(final String question) throws InterruptedException {
        return DialogFactory.showQuestionDialog(this, question);
    }

    /**
     * @inheritDoc
     */
    @Override
    public void showMessage(final String message) throws InterruptedException {
        DialogFactory.showMessageDialog(this, message, true);
    }

    /**
     * @param message .
     */
    public void showErrorMessage(final String message) {
        DialogFactory.showErrorDialog(this, message);
        dispose();
    }

    /**
     * @inheritDoc
     */
    @Override
    public void close(final String message) {
        try {
            DialogFactory.showMessageDialog(this, message, false, e -> dispose());
        } catch (InterruptedException e) {
        }
    }

    private void changeActionListener() {
        characterButtons.forEach(cb -> { 
            cb.removeActionListener(characterSelector); 
            cb.addActionListener(characterGuesser); 
        });
    }

}
