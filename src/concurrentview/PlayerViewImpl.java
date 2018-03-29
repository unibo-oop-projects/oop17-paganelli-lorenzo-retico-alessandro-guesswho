package concurrentview;

import java.awt.*;
import java.awt.Dialog.ModalityType;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.*;
import java.util.stream.Collectors;
import java.util.List;
import javax.swing.*;

import concurrentcontroller.Difficulty;
import concurrentcontroller.command.AskCommand;
import concurrentcontroller.command.ExitCommand;
import concurrentcontroller.command.GuessCommand;
import concurrentcontroller.command.SelectCommand;
import concurrentcontroller.playercontroller.HumanController;
import model.player.Player;
import model.question.Question;

import static utilities.Messages.*;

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
    private final List<MessageDialog> openedWindows = new LinkedList<>();
    private final Difficulty difficulty;
    private final HumanController observer;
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
    public PlayerViewImpl(final Difficulty difficulty, final HumanController observer, final Player player) {
        super();
        final JPanel south = new JPanel(new FlowLayout());
        final JPanel center = new JPanel(new FlowLayout());
        this.difficulty = difficulty;
        this.observer = observer;
        this.player = player;
        this.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(final WindowEvent e) {
                dispose();
                observer.execute(new ExitCommand(observer));
            }
        });
        characters = player.getAvailables().stream().map(c -> new JButton(c.getName())).collect(Collectors.toSet());
        characters.forEach(b -> b.addActionListener(e -> {
            if (hasSelected) {
                observer.execute(new GuessCommand(b.getText()));
            } else {
              characterSelected(b.getText());
            }
        }));
        questions = player.availableQuestions().stream().map(q -> new QuestionButton(q)).collect(Collectors.toSet());
        questions.forEach(b -> {
            b.addActionListener(e -> {
                observer.execute(new AskCommand(b.getQuestion()));
            });
        });
        questions.forEach(q -> q.setEnabled(false));
        characters.forEach(c -> center.add(c));
        questions.forEach(q -> south.add(q));
        this.getContentPane().add(BorderLayout.SOUTH, south);
        this.getContentPane().add(BorderLayout.CENTER, center);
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
        final MessageDialog dialog = new MessageDialog(this, OPPONTENT_ASK, ModalityType.DOCUMENT_MODAL);
        final JButton yesButton = new JButton(YES);
        final JButton noButton = new JButton(NO);

         yesButton.addActionListener(e -> {
                 dialog.setAnswer(true);
                 openedWindows.remove(dialog);
                 dialog.remove();
         });

         noButton.addActionListener(e -> {
                 dialog.setAnswer(false);
                 openedWindows.remove(dialog);
                 dialog.remove();
         });

         dialog.addButtons(BorderLayout.SOUTH, yesButton, noButton);
         dialog.addButtons(BorderLayout.CENTER, new JLabel(question));

         openedWindows.add(dialog);
         dialog.show(this);

         return dialog.getAnswer().orElseThrow(IllegalStateException::new);
    }
    /**
     * {@inheritDoc}
     */
    @Override
    public void showMessage(final String message) {
        final MessageDialog dialog = new MessageDialog(this, MESSAGE, ModalityType.DOCUMENT_MODAL);

        final JButton okButton = new JButton(OK);

         okButton.addActionListener(e -> {
             openedWindows.remove(dialog);
             dialog.setAnswer(true);
             dialog.remove();
         });

         dialog.addButtons(BorderLayout.SOUTH, okButton);
         dialog.addButtons(BorderLayout.CENTER, new JLabel(message));

         openedWindows.add(dialog);
         dialog.show(this);
         if (hasSelected) {
             dialog.getAnswer().orElseThrow(IllegalStateException::new);
         }
} 
    /**
     * {@inheritDoc}
     */
    @Override
    public void gameFinished(final String message) {
        if (!openedWindows.isEmpty()) {
            openedWindows.stream().forEach(e -> e.remove());
            openedWindows.clear();
        }
        final MessageDialog dialog = new MessageDialog(this, GAME_FINISHED, ModalityType.DOCUMENT_MODAL);
        final JButton okButton = new JButton("OK");

        okButton.addActionListener(e -> {
            dialog.remove();
            this.dispose();
        });

        dialog.addButtons(BorderLayout.SOUTH, okButton);
        dialog.addButtons(BorderLayout.CENTER, new JLabel(message));
        dialog.show(this);
    }

    private void characterSelected(final String name) {
        hasSelected = true;
        observer.execute(new SelectCommand(name, observer));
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
