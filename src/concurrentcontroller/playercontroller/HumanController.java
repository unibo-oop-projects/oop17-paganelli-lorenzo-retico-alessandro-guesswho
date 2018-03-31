package concurrentcontroller.playercontroller;

import model.player.*;
import model.question.Question;
import utilities.*;
import utilities.resources.Resources;

import static utilities.Messages.*;

import java.lang.reflect.InvocationTargetException;

import javax.swing.SwingUtilities;

import concurrentcontroller.*;
import concurrentcontroller.command.Command;
import concurrentview.PlayerView;
import concurrentview.PlayerViewImpl;

/**
 * 
 */
public class HumanController extends AbstractPlayerController implements PlayerController {

    private final PlayerView view;

    /**
     * @param diff .
     * @param controller .
     */
    public HumanController(final Difficulty diff, final PlayerViewObserver controller) {
        this(diff, new PlayerBuilderImpl().setAttempts(diff.getAttempts()).setCharacters(Resources.getCharacters()).build(), 
                controller);
    }

    HumanController(final Difficulty diff, final Player player, final PlayerViewObserver controller) {
        super(player, controller);
        view = new PlayerViewImpl(diff, this, player);
        SwingUtilities.invokeLater(() -> view.showMessage(SELECT));
    }

    /**
     *
     * @inheritDoc
     */
    @Override
    public void play() throws InvocationTargetException, InterruptedException {
        SwingUtilities.invokeAndWait(() -> view.setEnabled(true));
    }

    /**
     * 
     *@{inheritDoc}
     *
     */
    @Override
    public boolean ask(final Question question) throws InvocationTargetException, InterruptedException {
        final Answer answer = new Answer();
        SwingUtilities.invokeAndWait(() -> {
            answer.setAnswer(view.showQuestion(question.toString()));
        });
        if (answer.isTrue() != super.ask(question)) {
            SwingUtilities.invokeAndWait(() -> view.showMessage(HUMAN_LIED));
        }
        return super.ask(question);
    }

    /**
     * 
     * @{inheritDoc}
     * 
     */
    @Override
    public boolean guess(final String name) throws InvocationTargetException, InterruptedException {
        final Answer answer = new Answer();
        SwingUtilities.invokeAndWait(() -> answer.setAnswer(view.showQuestion(CHARACTER_QUESTION + name + QUESTION_SUFFIX)));
        if (answer.isTrue() != super.guess(name)) {
            SwingUtilities.invokeAndWait(() -> view.showMessage(HUMAN_LIED));
        }
        return super.guess(name);
    }

    /**
     *
     *@{inheritDoc}
     *
     */
    @Override
    public void registerAnswer(final Question question, final boolean answer) throws InvocationTargetException, InterruptedException {
        super.registerAnswer(question, answer);
        SwingUtilities.invokeAndWait(() -> this.registerView(answer));
    }

    /**
     *
     *@{inheritDoc}
     *
     */
    @Override
    public void registerAnswer(final String name, final boolean answer) throws InvocationTargetException, InterruptedException {
        super.registerAnswer(name, answer);
        SwingUtilities.invokeAndWait(() -> this.registerView(answer));
    }

    /**
     * 
     * @{inheritDoc}
     * 
     */
    @Override
    public void endGame(final Status status) throws InvocationTargetException, InterruptedException {
        SwingUtilities.invokeAndWait(() -> view.gameFinished(status.toString()));
        getController().finish();
    }
    /**
     * Executes the command.
     * @param command the command to execute.
     */
    public void execute(final Command command) {
        SwingUtilities.invokeLater(() -> view.setEnabled(false));
        new Thread(() -> command.execute(getController())).start();
    }

    private void registerView(final boolean answer) {
        view.showMessage(answer ? YES : NO);
        view.update();
    }

}
