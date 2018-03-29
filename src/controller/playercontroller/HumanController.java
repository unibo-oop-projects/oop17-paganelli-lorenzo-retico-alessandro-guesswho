package controller.playercontroller;

import static utilities.Messages.*;

import java.util.Locale;
import java.util.stream.Collectors;

import controller.Controller;
import controller.Difficulty;
import controller.PlayerViewObserver;
import model.player.*;
import model.question.Question;
import utilities.Resources;
import utilities.Utilities;
import view.PlayerView;
import view.PlayerViewImpl;

/***/
public class HumanController extends AbstractController implements PlayerController, PlayerViewObserver {

    private final PlayerView view;
    private final Controller controller;
    private Difficulty difficulty;

    /**
     * @param diff .
     * @param controller .
     */
    public HumanController(final Difficulty diff, final Controller controller) {
        this(new PlayerBuilderImpl().setAttempts(diff.getAttempts()).setCharacters(Resources.demoPack()).build(), 
                controller);
        Utilities.requireNonNull(diff);
        this.difficulty = diff;
    }

    HumanController(final Player player, final Controller controller) {
        super(player);
        Utilities.requireNonNull(controller);
        this.controller = controller;
        view = new PlayerViewImpl(this, player.availableQuestions().stream().collect(Collectors.toSet()), player.getAvailables());
        try {
            view.showMessage("please select your character", false);
        } catch (InterruptedException e) {
        }
    }

    /**
     * @iheritDoc
     */
    @Override
    public void play() {
        view.setEnabled(true);
    }

    /**
     * @iheritDoc
     */
    @Override
    public boolean askPlayer(final Question question) throws InterruptedException {
        Utilities.requireNonNull(question);
        if (view.showQuestion(question.toString()) != super.askPlayer(question)) {
            view.showMessage(LIAR, true);
        }
        return super.askPlayer(question);
    }

    /**
     * @iheritDoc
     */
    @Override
    public boolean guessPlayerCharacter(final String name) throws InterruptedException {
        Utilities.requireNonNull(name);
        if (view.showQuestion("Is it " + name + "?") != super.guessPlayerCharacter(name)) {
            view.showMessage(LIAR, true);
        }
        return super.guessPlayerCharacter(name);
    }

    /**
     * @iheritDoc
     */
    @Override
    public void registerAnswer(final Question question, final boolean answer) throws InterruptedException {
        super.registerAnswer(question, answer);
        this.updateView(answer);
    }

    /**
     * @iheritDoc
     */
    @Override
    public void registerAnswer(final String name, final boolean answer) throws InterruptedException {
        super.registerAnswer(name, answer);
        this.updateView(answer);
    }

    /**
     * @iheritDoc
     */
    @Override
    public void endGame(final Status status) {
        Utilities.requireNonNull(status);
        view.close(status.name().toLowerCase(Locale.ITALIAN), status == Status.OPPONENT_QUIT ? true : false);
    }

    /**
     * @iheritDoc
     */
    @Override
    public void askOpponent(final Question question) {
        Utilities.requireNonNull(question);
        view.setEnabled(false);
        controller.askOpponent(question);
    }

    /**
     * @iheritDoc
     */
    @Override
    public void guessOpponentCharacter(final String name) {
        Utilities.requireNonNull(name);
        view.setEnabled(false);
        controller.guessOpponentCharacter(name);
    }

    /**
     * @iheritDoc
     */
    @Override
    public void select(final String name) {
        Utilities.requireNonNull(name);
        view.setEnabled(false);
        getPlayer().select(name);
        controller.selected(this, name);
    }

    /**
     * @iheritDoc
     */
    @Override
    public void quit() {
        controller.quitGame(this);
    }

    private void updateView(final boolean answer) throws InterruptedException {
        view.showMessage(answer ? "yes" : "no", true);
        view.updateCharacters(getPlayer().getAvailables());
        if (difficulty != Difficulty.HARD) {
            view.updateQuestions(getPlayer().availableQuestions().stream().collect(Collectors.toSet()));
        }
    }

}
