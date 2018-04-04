package view.playerview;

import java.awt.*;
import java.awt.event.*;
import java.util.Arrays;
import java.util.Set;
import javax.swing.*;
import controller.*;
import model.character.Character;
import model.question.Question;
import utilities.Messages;
import utilities.Utilities;
import view.gamedialog.DialogFactory;
import static java.awt.BorderLayout.*;

/***/
public class PlayerViewImpl extends JFrame implements PlayerView {

    /***/
    private static final long serialVersionUID = 1L;
    private static final int GAP = 0;
    /***/
    public static final int BORD_THICKNESS = 3;

    private final SelectedPanel selectedPanel;
    private final CharactersPanel charactersPanel = new CharactersPanel();
    private final QuestionsPanel questionsPanel = new QuestionsPanel();
    private final ActionListener characterSelector;
    private final ActionListener characterGuesser;

    /**
     * @param observer .
     * @param startingAttempts .
     */
    public PlayerViewImpl(final PlayerViewObserver observer, final Integer startingAttempts) {
        super();
        Utilities.requireNonNull(observer, startingAttempts);
        selectedPanel = new SelectedPanel(startingAttempts);
        characterSelector = e -> { 
            charactersPanel.setEnabled(false);
            selectedPanel.setSelected(((JButton) e.getSource()).getText());
            this.changeActionListener();
            observer.select(((JButton) e.getSource()).getText());
        };
        characterGuesser = e -> observer.guessOpponentCharacter(((JButton) e.getSource()).getText());
        final ActionListener questionAsker = e -> observer.askOpponent(questionsPanel.getSelectedQuestion());
        charactersPanel.addActionListener(characterSelector);
        questionsPanel.addActionListener(questionAsker);
        this.setLayout(new BorderLayout(GAP, GAP));
        this.add(NORTH, selectedPanel);
        this.add(CENTER, charactersPanel);
        this.add(SOUTH, questionsPanel);
        this.pack();
        this.setMinimumSize(new Dimension(this.getWidth(), this.getHeight()));
        this.setLocation(Utilities.getScreenDimension().width / 2 - this.getSize().width / 2, 
                Utilities.getScreenDimension().height / 2 - this.getSize().height / 2);
        this.setDefaultCloseOperation(HIDE_ON_CLOSE);
        this.addWindowListener(new WindowAdapter() {
            public void windowClosing(final WindowEvent e) throws RuntimeException {
                dispose();
                observer.quit();
            }
        });
        this.setTitle(Messages.TITLE);
        this.setVisible(true);
    }

    /**
     * @inheritDoc
     */
    @Override
    public void setEnabled(final boolean b) {
        charactersPanel.setEnabled(b);
        questionsPanel.setEnabled(b);
    }

    /**
     * @inheritDoc
     */
    @Override
    public void updateCharacters(final Set<Character> remaining) {
        charactersPanel.update(remaining);
    }

    /**
     * @inheritDoc
     */
    @Override
    public void updateQuestions(final Set<Question> remaining) {
        questionsPanel.update(remaining);
    }

    /**
     * @inheritDoc
     */
    public void decreaseAttempts() {
        selectedPanel.decreaseAttempts();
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
    public void close(final String message, final Controller mainController) {
        Arrays.stream(getWindowListeners()).forEach(l -> removeWindowListener(l));
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        try {
            DialogFactory.showMessageDialog(this, message, false, e -> {
                dispose();
                mainController.finishedGame();
            });
        } catch (InterruptedException e) {
        }
    }

    private void changeActionListener() {
        charactersPanel.removeActionListener(characterSelector);
        charactersPanel.addActionListener(characterGuesser);
    }

}
